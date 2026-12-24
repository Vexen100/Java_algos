package pavlov24.core;

// следующее состояние, награда и конец эпизода
public record Transition(Position nextState, double reward, boolean terminal) {
}
