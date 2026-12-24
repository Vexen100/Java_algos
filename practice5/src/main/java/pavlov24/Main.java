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

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
// сравнение трёх алгоритмов на разных лабиринтах
public class Main {

    // запуск экспериментов и вывод результатов
    public static void main(String[] args) {
        long[] seeds = {497, 550, 763};
        for (long seed : seeds) {
            // один лабиринт для всех трёх алгоритмов
            Maze maze = MazeGenerator.generate(10, 10, seed);
            MazeGraphAdapter mazeGraph = new MazeGraphAdapter(maze);
            int startId = mazeGraph.idOf(maze.start());
            int goalId = mazeGraph.idOf(maze.goal());
            // кратчайший путь для сравнения
            BfsResult result = BreadthFirstSearch.findPath(mazeGraph.graph(), startId, goalId);

            System.out.println("seed = " + seed);
            System.out.println("Число вершин графа: " + mazeGraph.graph().vertexCount());
            if (!result.found()) {
                System.out.println("Путь до цели не найден.");
                continue;
            }

            System.out.println("BFS: длина пути = " + result.pathLength()
                    + ", извлечено вершин = " + result.visitedVertices());

            // планирование по известной среде
            ValueIterationResult planning = new ValueIteration(maze, 0.95, 1e-6, 10_000).solve();
            System.out.println("Value Iteration: проходов = " + planning.sweeps()
                    + ", обновлений = " + planning.updates()
                    + ", сходимость = " + planning.converged()
                    + ", длина маршрута = " + planning.pathLength());

            // новый агент для каждого лабиринта
            QLearningAgent agent = new QLearningAgent(
                    maze, maze.states(), maze.start(),
                    0.5, 0.95, 1.0, 0.995, 0.05, seed);
            QLearningResult learning = agent.train(2_000, 300);
            // процент успешных эпизодов
            double successRate = 100.0 * learning.successfulEpisodes() / learning.episodes();
            System.out.println("Q-learning: успешных эпизодов = " + learning.successfulEpisodes()
                    + " / " + learning.episodes()
                    + " (" + String.format(java.util.Locale.ROOT, "%.2f", successRate) + "%)"
                    + ", шагов обучения = " + learning.totalSteps()
                    + ", длина жадного маршрута = " + learning.pathLength()
                    + ", epsilon = " + String.format(java.util.Locale.ROOT, "%.3f", agent.epsilon()));
            System.out.println();
        }
    }
}
