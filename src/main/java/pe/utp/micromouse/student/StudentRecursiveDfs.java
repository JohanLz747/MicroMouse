package pe.utp.micromouse.student;

import pe.utp.micromouse.model.Direction;
import pe.utp.micromouse.model.Maze;
import pe.utp.micromouse.model.Position;
import pe.utp.micromouse.solver.MoveDecision;
import pe.utp.micromouse.solver.MoveResult;
import pe.utp.micromouse.solver.MouseSolver;
import pe.utp.micromouse.solver.SolverContext;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class StudentRecursiveDfs implements MouseSolver {

    private List<Direction> plan;
    private int index;

    @Override
    public String getName() {
        return "DFS recursivo del estudiante";
    }

    @Override
    public void reset() {
        plan = new ArrayList<>();
        index = 0;
    }

    @Override
    public MoveDecision nextMove(SolverContext context) {

        // Construir la ruta solo una vez
        if (plan.isEmpty()) {

            Maze maze = context.getMaze();

            if (maze == null) {
                return MoveDecision.stop("Este algoritmo requiere el modo Mapa completo");
            }

            Set<Position> visited = new HashSet<>();

            dfs(
                    maze,
                    context.getCurrentPosition(),
                    context.getGoalPosition(),
                    visited
            );
        }

        if (index < plan.size()) {
            return MoveDecision.move(plan.get(index++), "DFS recursivo");
        }

        return MoveDecision.stop("Meta alcanzada o sin ruta");
    }

    private boolean dfs(Maze maze,
                        Position current,
                        Position goal,
                        Set<Position> visited) {

        if (current.equals(goal))
            return true;

        visited.add(current);

        for (Direction d : maze.legalMoves(current)) {

            Position next = current.move(d);

            if (!visited.contains(next)) {

                plan.add(d);

                if (dfs(maze, next, goal, visited))
                    return true;

                // Backtracking
                plan.remove(plan.size() - 1);
            }
        }

        return false;
    }

    @Override
    public void onMoveResult(MoveResult result) {
    }
}