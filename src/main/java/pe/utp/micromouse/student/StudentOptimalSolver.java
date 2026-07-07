package pe.utp.micromouse.student;

import pe.utp.micromouse.model.Direction;
import pe.utp.micromouse.model.Maze;
import pe.utp.micromouse.model.Position;
import pe.utp.micromouse.solver.MoveDecision;
import pe.utp.micromouse.solver.MoveResult;
import pe.utp.micromouse.solver.MouseSolver;
import pe.utp.micromouse.solver.SolverContext;

import java.util.*;

public class StudentOptimalSolver implements MouseSolver {

    private List<Direction> path;
    private int index;

    @Override
    public String getName() {
        return "Selección óptima del estudiante";
    }

    @Override
    public void reset() {
        path = new ArrayList<>();
        index = 0;
    }

    @Override
    public MoveDecision nextMove(SolverContext context) {

        if (path.isEmpty()) {

            Maze maze = context.getMaze();

            if (maze == null) {
                return MoveDecision.stop("Este algoritmo requiere el modo Mapa completo");
            }

            calculateShortestPath(
                    maze,
                    context.getCurrentPosition(),
                    context.getGoalPosition()
            );
        }

        if (index < path.size()) {
            return MoveDecision.move(path.get(index++), "Ruta óptima (BFS)");
        }

        return MoveDecision.stop("Meta alcanzada");
    }

    private void calculateShortestPath(Maze maze, Position start, Position goal) {

        Queue<Position> queue = new LinkedList<>();
        Map<Position, Position> parent = new HashMap<>();

        queue.offer(start);
        parent.put(start, null);

        while (!queue.isEmpty()) {

            Position current = queue.poll();

            if (current.equals(goal))
                break;

            for (Direction d : maze.legalMoves(current)) {

                Position next = current.move(d);

                if (!parent.containsKey(next)) {
                    parent.put(next, current);
                    queue.offer(next);
                }
            }
        }

        if (!parent.containsKey(goal))
            return;

        List<Direction> reverse = new ArrayList<>();

        Position current = goal;

        while (!current.equals(start)) {

            Position previous = parent.get(current);

            reverse.add(previous.directionTo(current));

            current = previous;
        }

        Collections.reverse(reverse);

        path.addAll(reverse);
    }

    @Override
    public void onMoveResult(MoveResult result) {
        // No es necesario.
    }
}