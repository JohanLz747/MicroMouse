package pe.utp.micromouse.student;

import pe.utp.micromouse.model.Direction;
import pe.utp.micromouse.model.Position;
import pe.utp.micromouse.solver.MoveDecision;
import pe.utp.micromouse.solver.MoveResult;
import pe.utp.micromouse.solver.MouseSolver;
import pe.utp.micromouse.solver.SolverContext;

import java.util.HashSet;
import java.util.Set;
import java.util.Stack;

public class StudentBacktrackingSolver implements MouseSolver {

    private Stack<Position> path;
    private Set<Position> visited;

    @Override
    public String getName() {
        return "Backtracking del estudiante";
    }

    @Override
    public void reset() {
        path = new Stack<>();
        visited = new HashSet<>();
    }

    @Override
    public MoveDecision nextMove(SolverContext context) {

        Position current = context.getCurrentPosition();

        if (!visited.contains(current)) {
            visited.add(current);
            path.push(current);
        }

        // Buscar una celda no visitada
        for (Direction d : context.getLegalMoves()) {

            Position next = current.move(d);

            if (!visited.contains(next)) {
                return MoveDecision.move(d, "Explorando nueva celda");
            }
        }

        // No hay movimientos disponibles: retroceder
        if (path.size() > 1) {

            path.pop();

            Position previous = path.peek();

            Direction back = current.directionTo(previous);

            return MoveDecision.backtrack(back, "Retroceso");
        }

        return MoveDecision.stop("Laberinto explorado");
    }

    @Override
    public void onMoveResult(MoveResult result) {

        if (!result.isValid()) {
            return;
        }

        if (result.isReachedGoal()) {
            // Meta alcanzada
        }
    }
}