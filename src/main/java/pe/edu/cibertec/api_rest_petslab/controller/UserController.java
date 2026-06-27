package pe.edu.cibertec.api_rest_petslab.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibertec.api_rest_petslab.dto.GenericResponseDto;
import pe.edu.cibertec.api_rest_petslab.dto.UserRequestDto;
import pe.edu.cibertec.api_rest_petslab.dto.UserResponseDto;
import pe.edu.cibertec.api_rest_petslab.service.UserService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<GenericResponseDto<List<UserResponseDto>>> findAll() {

        List<UserResponseDto> users = userService.findAll();

        if (users.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        GenericResponseDto<List<UserResponseDto>> response =
                GenericResponseDto.<List<UserResponseDto>>builder()
                        .response(users)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @GetMapping("/{id}")
    public ResponseEntity<GenericResponseDto<UserResponseDto>> findById(
            @PathVariable Long id) {

        UserResponseDto user = userService.findById(id);

        GenericResponseDto<UserResponseDto> response =
                GenericResponseDto.<UserResponseDto>builder()
                        .response(user)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @PostMapping
    public ResponseEntity<GenericResponseDto<UserResponseDto>> save(
            @RequestBody UserRequestDto request) {

        UserResponseDto user = userService.save(request);

        GenericResponseDto<UserResponseDto> response =
                GenericResponseDto.<UserResponseDto>builder()
                        .response(user)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.CREATED);

    }

    @PutMapping("/{id}")
    public ResponseEntity<GenericResponseDto<UserResponseDto>> update(
            @PathVariable Long id,
            @RequestBody UserRequestDto request) {

        UserResponseDto user = userService.update(id, request);

        GenericResponseDto<UserResponseDto> response =
                GenericResponseDto.<UserResponseDto>builder()
                        .response(user)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        userService.delete(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

}