# Build and run the three parts of the project on Linux/macOS (Windows: see the .ps1 scripts).
# Requires JDK 21+ (pattern-matching switch, List.getFirst).
#
#   make                                  build both compilers
#   make run-csv FILE=csv/files/comma_csv.csv
#   make run-epp FILE=epp/files/bucles_y_condicionales.epp
#   make run-jasmin FILE=jasmin/For.j
#   make clean

JAVA     ?= java
JAVAC    ?= javac
JFLAGS   ?=
JVMFLAGS ?=
ANTLR    := lib/antlr4-4.13.2-complete.jar
JASMIN   := lib/jasmin.jar
BUILD    := build
NAME     ?= $(basename $(notdir $(FILE)))

.PHONY: all csv epp check-file run-csv run-epp run-jasmin clean

all: csv epp

csv: $(BUILD)/csv/.built
epp: $(BUILD)/epp/.built

$(BUILD)/csv/.built: $(wildcard csv/src/*.java) csv/src/csv.g4
	@rm -rf $(BUILD)/csv && mkdir -p $(BUILD)/csv/gen $(BUILD)/csv/classes
	$(JAVA) -jar $(ANTLR) -visitor -no-listener -Xexact-output-dir -o $(BUILD)/csv/gen csv/src/csv.g4
	$(JAVAC) $(JFLAGS) -cp $(ANTLR) -d $(BUILD)/csv/classes csv/src/*.java $(BUILD)/csv/gen/*.java
	@touch $@

$(BUILD)/epp/.built: $(wildcard epp/src/*.java) epp/src/eppLexer.g4 epp/src/eppParser.g4
	@rm -rf $(BUILD)/epp && mkdir -p $(BUILD)/epp/gen $(BUILD)/epp/classes
	$(JAVA) -jar $(ANTLR) -visitor -no-listener -Xexact-output-dir -o $(BUILD)/epp/gen epp/src/eppLexer.g4 epp/src/eppParser.g4
	$(JAVAC) $(JFLAGS) -cp $(ANTLR) -d $(BUILD)/epp/classes epp/src/*.java $(BUILD)/epp/gen/*.java
	@touch $@

check-file:
	@test -n "$(FILE)" || { echo "Usage: make $(MAKECMDGOALS) FILE=<path>"; exit 1; }

# CSV -> JSON-style output, printed and saved to build/out/<name>.json
run-csv: check-file csv
	@mkdir -p $(BUILD)/out
	$(JAVA) $(JVMFLAGS) -cp $(BUILD)/csv/classes:$(ANTLR) Main $(FILE) $(BUILD)/out/$(NAME).json
	@test -f $(BUILD)/out/$(NAME).json && cat $(BUILD)/out/$(NAME).json || true

# E++ -> Jasmin (build/out/<name>.j) -> JVM bytecode -> run.
# NAME must be a valid Java class name; override it if the file name is not one.
run-epp: check-file epp
	@mkdir -p $(BUILD)/out && rm -f $(BUILD)/out/$(NAME).j
	$(JAVA) $(JVMFLAGS) -cp $(BUILD)/epp/classes:$(ANTLR) Main $(FILE) $(BUILD)/out/$(NAME).j
	@test -f $(BUILD)/out/$(NAME).j || { echo "No Jasmin code generated (see errors above)."; exit 1; }
	$(JAVA) -jar $(JASMIN) -d $(BUILD)/out $(BUILD)/out/$(NAME).j
	$(JAVA) -cp $(BUILD)/out $(NAME)

# Assemble and run a hand-written Jasmin program (class name = file name)
run-jasmin: check-file
	@mkdir -p $(BUILD)/jasmin
	$(JAVA) -jar $(JASMIN) -d $(BUILD)/jasmin $(FILE)
	$(JAVA) -cp $(BUILD)/jasmin $(NAME)

clean:
	rm -rf $(BUILD) defaultJson.txt
