package com.ivan.accountservice.presentation.contrlollers;

import com.ivan.accountservice.application.movement.commands.createmovement.CreateMovementCommand;
import com.ivan.accountservice.application.movement.commands.createmovement.CreateMovementCommandHandler;
import com.ivan.accountservice.application.movement.commands.deletemovement.DeleteMovementCommand;
import com.ivan.accountservice.application.movement.commands.deletemovement.DeleteMovementCommandHandler;
import com.ivan.accountservice.application.movement.commands.updatemovement.UpdateMovementCommand;
import com.ivan.accountservice.application.movement.commands.updatemovement.UpdateMovementCommandHandler;
import com.ivan.accountservice.application.movement.queries.getallmovements.GetAllMovementsQuery;
import com.ivan.accountservice.application.movement.queries.getallmovements.GetAllMovementsQueryHandler;
import com.ivan.accountservice.application.movement.queries.queryobjects.MovementsResult;
import com.ivan.accountservice.application.movement.queries.getmovementbyid.GetMovementByIdQuery;
import com.ivan.accountservice.application.movement.queries.getmovementbyid.GetMovementByIdQueryHandler;
import com.ivan.accountservice.application.movement.queries.getmovementsbyaccountid.GetMovementsByAccountIdQuery;
import com.ivan.accountservice.application.movement.queries.getmovementsbyaccountid.GetMovementsByAccountIdQueryHandler;
import com.ivan.accountservice.application.movement.queries.queryobjects.MovementResult;
import com.ivan.accountservice.presentation.contracts.request.movement.CreateMovementRequest;
import com.ivan.accountservice.presentation.contracts.request.movement.UpdateMovementRequest;
import com.ivan.accountservice.presentation.contracts.response.movement.MovementResponse;
import com.ivan.accountservice.presentation.contracts.response.movement.MovementsResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.ivan.accountservice.application.movement.queries.getmovementsbydaterange.GetMovementsByAccountIdAndDateBetweenQuery;
import com.ivan.accountservice.application.movement.queries.getmovementsbydaterange.GetMovementsByAccountIdAndDateBetweenQueryHandler;
import java.time.LocalDateTime;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/movimientos")
public class MovementController {

    private final CreateMovementCommandHandler createMovementCommandHandler;
    private final UpdateMovementCommandHandler updateMovementCommandHandler;
    private final DeleteMovementCommandHandler deleteMovementCommandHandler;
    private final GetMovementByIdQueryHandler getMovementByIdQueryHandler;
    private final GetAllMovementsQueryHandler getAllMovementsQueryHandler;
    private final GetMovementsByAccountIdQueryHandler getMovementsByAccountIdQueryHandler;
    private final GetMovementsByAccountIdAndDateBetweenQueryHandler getMovementsByAccountIdAndDateBetweenQueryHandler;


    public MovementController(
            CreateMovementCommandHandler createMovementCommandHandler,
            UpdateMovementCommandHandler updateMovementCommandHandler,
            DeleteMovementCommandHandler deleteMovementCommandHandler,
            GetMovementByIdQueryHandler getMovementByIdQueryHandler,
            GetAllMovementsQueryHandler getAllMovementsQueryHandler,
            GetMovementsByAccountIdQueryHandler getMovementsByAccountIdQueryHandler,
            GetMovementsByAccountIdAndDateBetweenQueryHandler getMovementsByAccountIdAndDateBetweenQueryHandler
    ) {
        this.createMovementCommandHandler = createMovementCommandHandler;
        this.updateMovementCommandHandler = updateMovementCommandHandler;
        this.deleteMovementCommandHandler = deleteMovementCommandHandler;
        this.getMovementByIdQueryHandler = getMovementByIdQueryHandler;
        this.getAllMovementsQueryHandler = getAllMovementsQueryHandler;
        this.getMovementsByAccountIdQueryHandler = getMovementsByAccountIdQueryHandler;
        this.getMovementsByAccountIdAndDateBetweenQueryHandler = getMovementsByAccountIdAndDateBetweenQueryHandler;
    }


    @PostMapping
    public ResponseEntity<?> createMovement(@RequestBody CreateMovementRequest request) {
        CreateMovementCommand command = new CreateMovementCommand(
                request.accountId(),
                request.date(),
                request.movementType(),
                request.value()
        );

        createMovementCommandHandler.handle(command);

        return ResponseEntity.status(HttpStatus.CREATED).body("Movement created successfully");
    }

    @PutMapping
    public ResponseEntity<?> updateMovement(@RequestBody UpdateMovementRequest request) {
        UpdateMovementCommand command = new UpdateMovementCommand(
                request.movementId(),
                request.date(),
                request.movementType(),
                request.value()
        );

        updateMovementCommandHandler.handle(command);

        return ResponseEntity.ok("Movement updated successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMovement(@PathVariable UUID id) {
        DeleteMovementCommand command = new DeleteMovementCommand(id);
        deleteMovementCommandHandler.handle(command);
        return ResponseEntity.ok("Movement deleted successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovementResponse> getMovementById(@PathVariable UUID id) {
        GetMovementByIdQuery query = new GetMovementByIdQuery(id);
        MovementResult result = getMovementByIdQueryHandler.handle(query);

        MovementResponse response = new MovementResponse(
                result.movementId(),
                result.accountId(),
                result.date(),
                result.movementType(),
                result.value(),
                result.balance()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<MovementsResponse> getAllMovements() {
        GetAllMovementsQuery query = new GetAllMovementsQuery();
        MovementsResult result = getAllMovementsQueryHandler.handle(query);

        List<MovementResponse> movements = result.movements().stream()
                .map(movement -> new MovementResponse(
                        movement.movementId(),
                        movement.accountId(),
                        movement.date(),
                        movement.movementType(),
                        movement.value(),
                        movement.balance()
                ))
                .toList();

        MovementsResponse response = new MovementsResponse(movements);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/cuenta/{accountId}")
    public ResponseEntity<MovementsResponse> getMovementsByAccountId(@PathVariable UUID accountId) {
        GetMovementsByAccountIdQuery query = new GetMovementsByAccountIdQuery(accountId);
        MovementsResult result = getMovementsByAccountIdQueryHandler.handle(query);

        List<MovementResponse> movements = result.movements().stream()
                .map(movement -> new MovementResponse(
                        movement.movementId(),
                        movement.accountId(),
                        movement.date(),
                        movement.movementType(),
                        movement.value(),
                        movement.balance()
                ))
                .toList();

        MovementsResponse response = new MovementsResponse(movements);

        return ResponseEntity.ok(response);
    }
    @GetMapping("/cuenta/{accountId}/fechas")
    public ResponseEntity<MovementsResponse> getMovementsByAccountIdAndDateBetween(
            @PathVariable UUID accountId,
            @RequestParam LocalDateTime startDate,
            @RequestParam LocalDateTime endDate
    ) {
        GetMovementsByAccountIdAndDateBetweenQuery query =
                new GetMovementsByAccountIdAndDateBetweenQuery(accountId, startDate, endDate);

        MovementsResult result = getMovementsByAccountIdAndDateBetweenQueryHandler.handle(query);

        List<MovementResponse> movements = result.movements().stream()
                .map(movement -> new MovementResponse(
                        movement.movementId(),
                        movement.accountId(),
                        movement.date(),
                        movement.movementType(),
                        movement.value(),
                        movement.balance()
                ))
                .toList();

        MovementsResponse response = new MovementsResponse(movements);

        return ResponseEntity.ok(response);
    }

}