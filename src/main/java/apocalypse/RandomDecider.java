package apocalypse;

// decisió aleatòria d'infecció, separada per poder-la substituir als tests
public interface RandomDecider {
    boolean getsInfected(double pInfect);
}
