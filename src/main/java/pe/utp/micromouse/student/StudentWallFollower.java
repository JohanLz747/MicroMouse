package pe.utp.micromouse.student;

import pe.utp.micromouse.model.Direction;
import pe.utp.micromouse.model.SensorData;
import pe.utp.micromouse.solver.MoveDecision;
import pe.utp.micromouse.solver.MoveResult;
import pe.utp.micromouse.solver.MouseSolver;
import pe.utp.micromouse.solver.SolverContext;

public class StudentWallFollower implements MouseSolver {

    // El ratón comienza mirando al norte
    private Direction currentDirection = Direction.NORTH;

    @Override
    public String getName() {
        return "Seguidor de pared (Estudiante)";
    }

    @Override
    public void reset() {
        currentDirection = Direction.NORTH;
    }

    @Override
    public MoveDecision nextMove(SolverContext context) {

        SensorData sensors = context.getSensors();

        Direction right = currentDirection.right();
        Direction front = currentDirection;
        Direction left = currentDirection.left();
        Direction back = currentDirection.opposite();

        // 1. Intentar girar a la derecha
        if (sensors.isOpen(right) && context.getLegalMoves().contains(right)) {
            currentDirection = right;
            return MoveDecision.move(right, "Gira a la derecha");
        }

        // 2. Seguir recto
        if (sensors.isOpen(front) && context.getLegalMoves().contains(front)) {
            return MoveDecision.move(front, "Avanza recto");
        }

        // 3. Girar a la izquierda
        if (sensors.isOpen(left) && context.getLegalMoves().contains(left)) {
            currentDirection = left;
            return MoveDecision.move(left, "Gira a la izquierda");
        }

        // 4. Retroceder
        if (sensors.isOpen(back) && context.getLegalMoves().contains(back)) {
            currentDirection = back;
            return MoveDecision.move(back, "Retrocede");
        }

        return MoveDecision.stop("No existen movimientos posibles");
    }

    @Override
    public void onMoveResult(MoveResult result) {
        // No es necesario hacer nada para esta estrategia.
    }
}