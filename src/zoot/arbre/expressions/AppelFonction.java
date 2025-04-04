package zoot.arbre.expressions;

import zoot.FabriqueDEtiquettes;
import zoot.analyse.CodesLexicaux;
import zoot.exceptions.AnalyseSemantiqueException;
import zoot.tds.TableDeSymboles;

import java.util.ArrayList;
import java.util.Collections;

public class AppelFonction extends Expression {
    private final String id;
    private int type = -1;
    private final ArrayList<Expression> params;

    public AppelFonction(String idf, ArrayList<Expression> params, int n) {
        super(n);
        id = idf;
        this.params = params;
    }

    public String getId() {
        return id;
    }

    @Override
    public void verifier() {
        TableDeSymboles.getInstance().identifierFonction(id, params.size(), getNoLigne());
    }

    @Override
    public String toMIPS() {
        StringBuilder mipsCode = new StringBuilder();
        // Reverse params to push them in the correct order for the stack (if using stack for parameter passing)
        Collections.reverse(params);

        // Evaluate each parameter and store results on the stack
        mipsCode.append("""
                        move $s7, $sp
                    """
                    );
        for (Expression param : params) {
            mipsCode.append(param.toMIPS());
            mipsCode.append("""
                    # Push parameter onto the stack
                    sw $v0, 0($sp)
                    addi $sp, $sp, -4
                """);
        }

        mipsCode.append(String.format("""
                    # Save return address
                    sw $ra, 0($sp)
                    addi $sp, $sp, -4
                    # Call function %s
                    jal %s
                    # Move result from $v0 to $t0 (if needed elsewhere)
                    move $t0, $v0

                    # Clean up the stack (if parameters were pushed onto the stack)
                    addi $sp, $sp, %d
                """, this.id + "_" + params.size(), this.id + "_" + params.size(), params.size() * 4));

        // Revert the parameter order back to original after processing
        Collections.reverse(params);

        return mipsCode.toString();
    }


    @Override
    public String outputMips() {
        switch (getType()) {
            case CodesLexicaux.ENTIER -> {
                return """
                            # Affichage de l'entier
                            move $a0, $v0
                            li $v0, 1
                            syscall
                    """;
            }
            case CodesLexicaux.BOOLEEN -> {
                int etiquette = FabriqueDEtiquettes.nouvelleEtiquetteAppelBooleen();
                return String.format("""
                            # Affichage du booleen
                            beqz $v0, faux%d
                            la $a0, booleenVrai
                            j finEcritureBooleen%d
                    faux%d:
                            la $a0, booleenFaux
                    finEcritureBooleen%d:
                            li $v0, 4
                            syscall
                    """, etiquette, etiquette, etiquette, etiquette);
            }
            default -> throw new AnalyseSemantiqueException("Type inconnu", getNoLigne());
        }
    }

    @Override
    public int getType() {
        try {
            if (type == -1) {
                type = TableDeSymboles.getInstance().identifierFonction(id, params.size(), getNoLigne()).getTypeSymbole();
            }
        } catch (AnalyseSemantiqueException e) {
            System.out.println(e.getMessage());
            System.exit(1);
        }
        return type;
    }

    @Override
    public int getNombreDePlaces() {
        return 1;
    }
}
