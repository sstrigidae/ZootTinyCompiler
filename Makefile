SHELL := bash
.ONESHELL:
.SHELLFLAGS := -eu -o pipefail -c
.DELETE_ON_ERROR:
MAKEFLAGS += --warn-undefined-variables
MAKEFLAGS += --no-builtin-rules

JAVA=java
JAVAC=javac
JFLEX=ext/jflex-1.6.1.jar
CUP=ext/java-cup-11a.jar
MARS=ext/Mars4_5.jar
BUILDDIR=build
SOURCEDIR=src
TESTDIR=tests
TARGET=zoot0

GENERATED = $(SOURCEDIR)/zoot/analyse/AnalyseurSyntaxique.java $(SOURCEDIR)/zoot/analyse/CodesLexicaux.java $(SOURCEDIR)/zoot/analyse/AnalyseurLexical.java
SOURCES   = $(GENERATED) $(shell find $(SOURCEDIR) -name '*.java' -not -path '*/analyse/*')
BYTECODE  = $(patsubst $(SOURCEDIR)/%.java, $(BUILDDIR)/%.class, $(SOURCES))
TESTS     = $(patsubst $(TESTDIR)/$(TARGET)/%.zoot, $(BUILDDIR)/tests/%.zoot, $(wildcard $(TESTDIR)/$(TARGET)/*.zoot))

.PHONY: run clean

all: dir $(GENERATED) $(BYTECODE) $(BUILDDIR)/$(TARGET).jar

$(BUILDDIR)/$(TARGET).jar: $(BYTECODE)
	@printf "Manifest-Version: 1.0\nMain-Class: zoot.Zoot\nCreated-By: University of Lorraine"> $(BUILDDIR)/manifest.txt
	mkdir -p $(BUILDDIR)/tmp_extract
	unzip -o -qq $(CUP) -d $(BUILDDIR)/tmp_extract
	jar -cvfm $(BUILDDIR)/$(TARGET).jar $(BUILDDIR)/manifest.txt -C $(BUILDDIR)/tmp_extract . -C $(BUILDDIR) .

$(BUILDDIR)/%.class: $(SOURCEDIR)/%.java
	@echo $< $@
	@$(JAVAC) -d build -classpath .:$(CUP):$(SOURCEDIR) $<

$(SOURCEDIR)/zoot/analyse/AnalyseurSyntaxique.java $(SOURCEDIR)/zoot/analyse/CodesLexicaux.java: $(SOURCEDIR)/zoot/analyse/Grammaire.cup
	@$(JAVA) -jar $(CUP) -symbols CodesLexicaux -parser AnalyseurSyntaxique $(SOURCEDIR)/zoot/analyse/Grammaire.cup
	@mv CodesLexicaux.java $(SOURCEDIR)/zoot/analyse
	@mv AnalyseurSyntaxique.java $(SOURCEDIR)/zoot/analyse/

$(SOURCEDIR)/zoot/analyse/AnalyseurLexical.java: $(SOURCEDIR)/zoot/analyse/UnitesLexicales.jflex
	@$(JAVA) -jar $(JFLEX) $(SOURCEDIR)/zoot/analyse/UnitesLexicales.jflex

dir:
	@mkdir -p $(BUILDDIR)

clean:
	@rm -rf build
	@rm -f $(GENERATED)

tests: $(BUILDDIR)/tests $(BUILDDIR)/$(TARGET).jar
	@for ZOOT in $(TESTS) ; do \
		echo $$ZOOT ; \
		$(JAVA) -jar $(BUILDDIR)/$(TARGET).jar $$ZOOT ; \
		MIPS=$$(echo $$ZOOT|sed 's/\.zoot/.mips/') ; \
		REF=$$(echo $$ZOOT|sed 's/\.zoot/.out/') ; \
		if [ -f $$MIPS ]; then \
			$(JAVA) -jar $(MARS) $$MIPS | sed -e '/MARS 4.5/d' -e '/^$$/d' | diff $$REF - ; \
		fi \
	done

$(BUILDDIR)/tests:
	@mkdir -p $(BUILDDIR)/tests
	@cp -r $(TESTDIR)/$(TARGET)/* $(BUILDDIR)/tests/


