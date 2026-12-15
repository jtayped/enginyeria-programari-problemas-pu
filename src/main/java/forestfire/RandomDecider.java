package forestfire;

// decisions aleatories que necessita una cel·la, separades per poder-les substituir als tests
public interface RandomDecider {
    boolean burnsSpontaneously(double pBurn);

    boolean treeGrows(double pGrowth);
}
