package pavlov24;

import pavlov24.core.Maze;
import pavlov24.core.MazeGenerator;
import pavlov24.graph.BfsResult;
import pavlov24.graph.BreadthFirstSearch;
import pavlov24.graph.MazeGraphAdapter;
import pavlov24.planning.QLearningAgent;
import pavlov24.planning.QLearningResult;
import pavlov24.planning.ValueIteration;
import pavlov24.planning.ValueIterationResult;

import java.util.Locale;

// сравнение алгоритмов на разных лабиринтах
public class Main {

    // запуск экспериментов с разными seed
    public static void main(String[] args) {
        long[] seeds = {497, 550, 763};
        for (long seed : seeds) {
            compare(seed);
            System.out.println();
        }
    }

    // сравнение на одном лабиринте
    private static void compare(long seed) {
        Maze maze = MazeGenerator.generate(10, 10, seed);
        MazeGraphAdapter mazeGraph = new MazeGraphAdapter(maze);
        int startId = mazeGraph.idOf(maze.start());
        int goalId = mazeGraph.idOf(maze.goal());

        System.out.println("seed = " + seed);
        System.out.println("Число вершин графа: " + mazeGraph.graph().vertexCount());

        // кратчайший путь через граф
        BfsResult result = BreadthFirstSearch.findPath(mazeGraph.graph(), startId, goalId);
        System.out.println("BFS: длина пути = " + result.pathLength()
                + ", извлечено вершин = " + result.visitedVertices());

        // планирование по известной среде
        ValueIterationResult planning = new ValueIteration(maze, 0.95, 1e-6, 10_000).solve();
        System.out.println("Value Iteration: проходов = " + planning.sweeps()
                + ", обновлений = " + planning.updates()
                + ", сходимость = " + planning.converged()
                + ", длина маршрута = " + planning.pathLength());

        // обучение агента
        QLearningAgent agent = new QLearningAgent(
                maze, maze.states(), maze.start(),
                0.5, 0.95, 1.0, 0.995, 0.05, seed);
        QLearningResult learning = agent.train(2_000, 300);

        // доля успешных эпизодов
        double successRate = 100.0 * learning.successfulEpisodes() / learning.episodes();
        System.out.println("Q-learning: успешных эпизодов = " + learning.successfulEpisodes()
                + " / " + learning.episodes()
                + " (" + String.format(Locale.ROOT, "%.2f", successRate) + "%)"
                + ", шагов обучения = " + learning.totalSteps()
                + ", длина жадного маршрута = " + learning.pathLength()
                + ", epsilon = " + String.format(Locale.ROOT, "%.3f", agent.epsilon()));
    }
}
