// Generated from csv/src/csv.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class csvParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		QUOTED=1, UNQUOTED=2, SEMICOLON=3, COMMA=4, BAR=5, NEWLINE=6, WS=7;
	public static final int
		RULE_structure = 0, RULE_semi_file = 1, RULE_comma_file = 2, RULE_bar_file = 3, 
		RULE_semi_header = 4, RULE_comma_header = 5, RULE_bar_header = 6, RULE_semi_content = 7, 
		RULE_comma_content = 8, RULE_bar_content = 9, RULE_semi_line = 10, RULE_comma_line = 11, 
		RULE_bar_line = 12, RULE_field = 13;
	private static String[] makeRuleNames() {
		return new String[] {
			"structure", "semi_file", "comma_file", "bar_file", "semi_header", "comma_header", 
			"bar_header", "semi_content", "comma_content", "bar_content", "semi_line", 
			"comma_line", "bar_line", "field"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, "';'", "','", "'|'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "QUOTED", "UNQUOTED", "SEMICOLON", "COMMA", "BAR", "NEWLINE", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "csv.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public csvParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StructureContext extends ParserRuleContext {
		public Semi_fileContext semi_file() {
			return getRuleContext(Semi_fileContext.class,0);
		}
		public Comma_fileContext comma_file() {
			return getRuleContext(Comma_fileContext.class,0);
		}
		public Bar_fileContext bar_file() {
			return getRuleContext(Bar_fileContext.class,0);
		}
		public StructureContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_structure; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof csvVisitor ) return ((csvVisitor<? extends T>)visitor).visitStructure(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StructureContext structure() throws RecognitionException {
		StructureContext _localctx = new StructureContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_structure);
		try {
			setState(31);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,0,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(28);
				semi_file();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(29);
				comma_file();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(30);
				bar_file();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Semi_fileContext extends ParserRuleContext {
		public Semi_headerContext header;
		public Semi_contentContext content;
		public TerminalNode EOF() { return getToken(csvParser.EOF, 0); }
		public Semi_headerContext semi_header() {
			return getRuleContext(Semi_headerContext.class,0);
		}
		public Semi_contentContext semi_content() {
			return getRuleContext(Semi_contentContext.class,0);
		}
		public Semi_fileContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_semi_file; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof csvVisitor ) return ((csvVisitor<? extends T>)visitor).visitSemi_file(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Semi_fileContext semi_file() throws RecognitionException {
		Semi_fileContext _localctx = new Semi_fileContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_semi_file);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(33);
			((Semi_fileContext)_localctx).header = semi_header();
			setState(34);
			((Semi_fileContext)_localctx).content = semi_content();
			setState(35);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Comma_fileContext extends ParserRuleContext {
		public Comma_headerContext header;
		public Comma_contentContext content;
		public TerminalNode EOF() { return getToken(csvParser.EOF, 0); }
		public Comma_headerContext comma_header() {
			return getRuleContext(Comma_headerContext.class,0);
		}
		public Comma_contentContext comma_content() {
			return getRuleContext(Comma_contentContext.class,0);
		}
		public Comma_fileContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_comma_file; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof csvVisitor ) return ((csvVisitor<? extends T>)visitor).visitComma_file(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Comma_fileContext comma_file() throws RecognitionException {
		Comma_fileContext _localctx = new Comma_fileContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_comma_file);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(37);
			((Comma_fileContext)_localctx).header = comma_header();
			setState(38);
			((Comma_fileContext)_localctx).content = comma_content();
			setState(39);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Bar_fileContext extends ParserRuleContext {
		public Bar_headerContext header;
		public Bar_contentContext content;
		public TerminalNode EOF() { return getToken(csvParser.EOF, 0); }
		public Bar_headerContext bar_header() {
			return getRuleContext(Bar_headerContext.class,0);
		}
		public Bar_contentContext bar_content() {
			return getRuleContext(Bar_contentContext.class,0);
		}
		public Bar_fileContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bar_file; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof csvVisitor ) return ((csvVisitor<? extends T>)visitor).visitBar_file(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Bar_fileContext bar_file() throws RecognitionException {
		Bar_fileContext _localctx = new Bar_fileContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_bar_file);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(41);
			((Bar_fileContext)_localctx).header = bar_header();
			setState(42);
			((Bar_fileContext)_localctx).content = bar_content();
			setState(43);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Semi_headerContext extends ParserRuleContext {
		public Semi_lineContext semi_line() {
			return getRuleContext(Semi_lineContext.class,0);
		}
		public TerminalNode NEWLINE() { return getToken(csvParser.NEWLINE, 0); }
		public Semi_headerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_semi_header; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof csvVisitor ) return ((csvVisitor<? extends T>)visitor).visitSemi_header(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Semi_headerContext semi_header() throws RecognitionException {
		Semi_headerContext _localctx = new Semi_headerContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_semi_header);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(45);
			semi_line();
			setState(46);
			match(NEWLINE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Comma_headerContext extends ParserRuleContext {
		public Comma_lineContext comma_line() {
			return getRuleContext(Comma_lineContext.class,0);
		}
		public TerminalNode NEWLINE() { return getToken(csvParser.NEWLINE, 0); }
		public Comma_headerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_comma_header; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof csvVisitor ) return ((csvVisitor<? extends T>)visitor).visitComma_header(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Comma_headerContext comma_header() throws RecognitionException {
		Comma_headerContext _localctx = new Comma_headerContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_comma_header);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(48);
			comma_line();
			setState(49);
			match(NEWLINE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Bar_headerContext extends ParserRuleContext {
		public Bar_lineContext bar_line() {
			return getRuleContext(Bar_lineContext.class,0);
		}
		public TerminalNode NEWLINE() { return getToken(csvParser.NEWLINE, 0); }
		public Bar_headerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bar_header; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof csvVisitor ) return ((csvVisitor<? extends T>)visitor).visitBar_header(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Bar_headerContext bar_header() throws RecognitionException {
		Bar_headerContext _localctx = new Bar_headerContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_bar_header);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(51);
			bar_line();
			setState(52);
			match(NEWLINE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Semi_contentContext extends ParserRuleContext {
		public List<Semi_lineContext> semi_line() {
			return getRuleContexts(Semi_lineContext.class);
		}
		public Semi_lineContext semi_line(int i) {
			return getRuleContext(Semi_lineContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(csvParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(csvParser.NEWLINE, i);
		}
		public Semi_contentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_semi_content; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof csvVisitor ) return ((csvVisitor<? extends T>)visitor).visitSemi_content(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Semi_contentContext semi_content() throws RecognitionException {
		Semi_contentContext _localctx = new Semi_contentContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_semi_content);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(59);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(54);
					semi_line();
					setState(55);
					match(NEWLINE);
					}
					} 
				}
				setState(61);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			}
			setState(63);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 14L) != 0)) {
				{
				setState(62);
				semi_line();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Comma_contentContext extends ParserRuleContext {
		public List<Comma_lineContext> comma_line() {
			return getRuleContexts(Comma_lineContext.class);
		}
		public Comma_lineContext comma_line(int i) {
			return getRuleContext(Comma_lineContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(csvParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(csvParser.NEWLINE, i);
		}
		public Comma_contentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_comma_content; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof csvVisitor ) return ((csvVisitor<? extends T>)visitor).visitComma_content(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Comma_contentContext comma_content() throws RecognitionException {
		Comma_contentContext _localctx = new Comma_contentContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_comma_content);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(70);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,3,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(65);
					comma_line();
					setState(66);
					match(NEWLINE);
					}
					} 
				}
				setState(72);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,3,_ctx);
			}
			setState(74);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 22L) != 0)) {
				{
				setState(73);
				comma_line();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Bar_contentContext extends ParserRuleContext {
		public List<Bar_lineContext> bar_line() {
			return getRuleContexts(Bar_lineContext.class);
		}
		public Bar_lineContext bar_line(int i) {
			return getRuleContext(Bar_lineContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(csvParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(csvParser.NEWLINE, i);
		}
		public Bar_contentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bar_content; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof csvVisitor ) return ((csvVisitor<? extends T>)visitor).visitBar_content(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Bar_contentContext bar_content() throws RecognitionException {
		Bar_contentContext _localctx = new Bar_contentContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_bar_content);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(81);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,5,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(76);
					bar_line();
					setState(77);
					match(NEWLINE);
					}
					} 
				}
				setState(83);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,5,_ctx);
			}
			setState(85);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 38L) != 0)) {
				{
				setState(84);
				bar_line();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Semi_lineContext extends ParserRuleContext {
		public List<FieldContext> field() {
			return getRuleContexts(FieldContext.class);
		}
		public FieldContext field(int i) {
			return getRuleContext(FieldContext.class,i);
		}
		public List<TerminalNode> SEMICOLON() { return getTokens(csvParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(csvParser.SEMICOLON, i);
		}
		public Semi_lineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_semi_line; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof csvVisitor ) return ((csvVisitor<? extends T>)visitor).visitSemi_line(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Semi_lineContext semi_line() throws RecognitionException {
		Semi_lineContext _localctx = new Semi_lineContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_semi_line);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(87);
			field();
			setState(90); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(88);
				match(SEMICOLON);
				setState(89);
				field();
				}
				}
				setState(92); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==SEMICOLON );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Comma_lineContext extends ParserRuleContext {
		public List<FieldContext> field() {
			return getRuleContexts(FieldContext.class);
		}
		public FieldContext field(int i) {
			return getRuleContext(FieldContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(csvParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(csvParser.COMMA, i);
		}
		public Comma_lineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_comma_line; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof csvVisitor ) return ((csvVisitor<? extends T>)visitor).visitComma_line(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Comma_lineContext comma_line() throws RecognitionException {
		Comma_lineContext _localctx = new Comma_lineContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_comma_line);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(94);
			field();
			setState(97); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(95);
				match(COMMA);
				setState(96);
				field();
				}
				}
				setState(99); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==COMMA );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Bar_lineContext extends ParserRuleContext {
		public List<FieldContext> field() {
			return getRuleContexts(FieldContext.class);
		}
		public FieldContext field(int i) {
			return getRuleContext(FieldContext.class,i);
		}
		public List<TerminalNode> BAR() { return getTokens(csvParser.BAR); }
		public TerminalNode BAR(int i) {
			return getToken(csvParser.BAR, i);
		}
		public Bar_lineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bar_line; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof csvVisitor ) return ((csvVisitor<? extends T>)visitor).visitBar_line(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Bar_lineContext bar_line() throws RecognitionException {
		Bar_lineContext _localctx = new Bar_lineContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_bar_line);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(101);
			field();
			setState(104); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(102);
				match(BAR);
				setState(103);
				field();
				}
				}
				setState(106); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==BAR );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FieldContext extends ParserRuleContext {
		public TerminalNode UNQUOTED() { return getToken(csvParser.UNQUOTED, 0); }
		public TerminalNode QUOTED() { return getToken(csvParser.QUOTED, 0); }
		public FieldContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_field; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof csvVisitor ) return ((csvVisitor<? extends T>)visitor).visitField(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FieldContext field() throws RecognitionException {
		FieldContext _localctx = new FieldContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_field);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(109);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==QUOTED || _la==UNQUOTED) {
				{
				setState(108);
				_la = _input.LA(1);
				if ( !(_la==QUOTED || _la==UNQUOTED) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u0007p\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0001\u0000\u0001\u0000\u0001\u0000\u0003\u0000"+
		" \b\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0005\u0007:\b\u0007\n\u0007\f\u0007=\t\u0007\u0001\u0007"+
		"\u0003\u0007@\b\u0007\u0001\b\u0001\b\u0001\b\u0005\bE\b\b\n\b\f\bH\t"+
		"\b\u0001\b\u0003\bK\b\b\u0001\t\u0001\t\u0001\t\u0005\tP\b\t\n\t\f\tS"+
		"\t\t\u0001\t\u0003\tV\b\t\u0001\n\u0001\n\u0001\n\u0004\n[\b\n\u000b\n"+
		"\f\n\\\u0001\u000b\u0001\u000b\u0001\u000b\u0004\u000bb\b\u000b\u000b"+
		"\u000b\f\u000bc\u0001\f\u0001\f\u0001\f\u0004\fi\b\f\u000b\f\f\fj\u0001"+
		"\r\u0003\rn\b\r\u0001\r\u0000\u0000\u000e\u0000\u0002\u0004\u0006\b\n"+
		"\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u0000\u0001\u0001\u0000\u0001"+
		"\u0002m\u0000\u001f\u0001\u0000\u0000\u0000\u0002!\u0001\u0000\u0000\u0000"+
		"\u0004%\u0001\u0000\u0000\u0000\u0006)\u0001\u0000\u0000\u0000\b-\u0001"+
		"\u0000\u0000\u0000\n0\u0001\u0000\u0000\u0000\f3\u0001\u0000\u0000\u0000"+
		"\u000e;\u0001\u0000\u0000\u0000\u0010F\u0001\u0000\u0000\u0000\u0012Q"+
		"\u0001\u0000\u0000\u0000\u0014W\u0001\u0000\u0000\u0000\u0016^\u0001\u0000"+
		"\u0000\u0000\u0018e\u0001\u0000\u0000\u0000\u001am\u0001\u0000\u0000\u0000"+
		"\u001c \u0003\u0002\u0001\u0000\u001d \u0003\u0004\u0002\u0000\u001e "+
		"\u0003\u0006\u0003\u0000\u001f\u001c\u0001\u0000\u0000\u0000\u001f\u001d"+
		"\u0001\u0000\u0000\u0000\u001f\u001e\u0001\u0000\u0000\u0000 \u0001\u0001"+
		"\u0000\u0000\u0000!\"\u0003\b\u0004\u0000\"#\u0003\u000e\u0007\u0000#"+
		"$\u0005\u0000\u0000\u0001$\u0003\u0001\u0000\u0000\u0000%&\u0003\n\u0005"+
		"\u0000&\'\u0003\u0010\b\u0000\'(\u0005\u0000\u0000\u0001(\u0005\u0001"+
		"\u0000\u0000\u0000)*\u0003\f\u0006\u0000*+\u0003\u0012\t\u0000+,\u0005"+
		"\u0000\u0000\u0001,\u0007\u0001\u0000\u0000\u0000-.\u0003\u0014\n\u0000"+
		"./\u0005\u0006\u0000\u0000/\t\u0001\u0000\u0000\u000001\u0003\u0016\u000b"+
		"\u000012\u0005\u0006\u0000\u00002\u000b\u0001\u0000\u0000\u000034\u0003"+
		"\u0018\f\u000045\u0005\u0006\u0000\u00005\r\u0001\u0000\u0000\u000067"+
		"\u0003\u0014\n\u000078\u0005\u0006\u0000\u00008:\u0001\u0000\u0000\u0000"+
		"96\u0001\u0000\u0000\u0000:=\u0001\u0000\u0000\u0000;9\u0001\u0000\u0000"+
		"\u0000;<\u0001\u0000\u0000\u0000<?\u0001\u0000\u0000\u0000=;\u0001\u0000"+
		"\u0000\u0000>@\u0003\u0014\n\u0000?>\u0001\u0000\u0000\u0000?@\u0001\u0000"+
		"\u0000\u0000@\u000f\u0001\u0000\u0000\u0000AB\u0003\u0016\u000b\u0000"+
		"BC\u0005\u0006\u0000\u0000CE\u0001\u0000\u0000\u0000DA\u0001\u0000\u0000"+
		"\u0000EH\u0001\u0000\u0000\u0000FD\u0001\u0000\u0000\u0000FG\u0001\u0000"+
		"\u0000\u0000GJ\u0001\u0000\u0000\u0000HF\u0001\u0000\u0000\u0000IK\u0003"+
		"\u0016\u000b\u0000JI\u0001\u0000\u0000\u0000JK\u0001\u0000\u0000\u0000"+
		"K\u0011\u0001\u0000\u0000\u0000LM\u0003\u0018\f\u0000MN\u0005\u0006\u0000"+
		"\u0000NP\u0001\u0000\u0000\u0000OL\u0001\u0000\u0000\u0000PS\u0001\u0000"+
		"\u0000\u0000QO\u0001\u0000\u0000\u0000QR\u0001\u0000\u0000\u0000RU\u0001"+
		"\u0000\u0000\u0000SQ\u0001\u0000\u0000\u0000TV\u0003\u0018\f\u0000UT\u0001"+
		"\u0000\u0000\u0000UV\u0001\u0000\u0000\u0000V\u0013\u0001\u0000\u0000"+
		"\u0000WZ\u0003\u001a\r\u0000XY\u0005\u0003\u0000\u0000Y[\u0003\u001a\r"+
		"\u0000ZX\u0001\u0000\u0000\u0000[\\\u0001\u0000\u0000\u0000\\Z\u0001\u0000"+
		"\u0000\u0000\\]\u0001\u0000\u0000\u0000]\u0015\u0001\u0000\u0000\u0000"+
		"^a\u0003\u001a\r\u0000_`\u0005\u0004\u0000\u0000`b\u0003\u001a\r\u0000"+
		"a_\u0001\u0000\u0000\u0000bc\u0001\u0000\u0000\u0000ca\u0001\u0000\u0000"+
		"\u0000cd\u0001\u0000\u0000\u0000d\u0017\u0001\u0000\u0000\u0000eh\u0003"+
		"\u001a\r\u0000fg\u0005\u0005\u0000\u0000gi\u0003\u001a\r\u0000hf\u0001"+
		"\u0000\u0000\u0000ij\u0001\u0000\u0000\u0000jh\u0001\u0000\u0000\u0000"+
		"jk\u0001\u0000\u0000\u0000k\u0019\u0001\u0000\u0000\u0000ln\u0007\u0000"+
		"\u0000\u0000ml\u0001\u0000\u0000\u0000mn\u0001\u0000\u0000\u0000n\u001b"+
		"\u0001\u0000\u0000\u0000\u000b\u001f;?FJQU\\cjm";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}