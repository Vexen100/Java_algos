package pavlov24.core;

// правила взаимодействия агента со средой
public interface Environment {

    // результат действия в текущей клетке
    Transition step(Position state, Action action);
    // проверка достижения цели
    boolean isTerminal(Position state);

}
