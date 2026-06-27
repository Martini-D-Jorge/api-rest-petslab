package pe.edu.cibertec.api_rest_petslab.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibertec.api_rest_petslab.dto.GenericResponseDto;
import pe.edu.cibertec.api_rest_petslab.dto.LoginRequestDto;
import pe.edu.cibertec.api_rest_petslab.dto.LoginResponseDto;
import pe.edu.cibertec.api_rest_petslab.service.AuthService;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<GenericResponseDto<LoginResponseDto>> login(
            @RequestBody LoginRequestDto request) {

        LoginResponseDto login = authService.login(request);

        GenericResponseDto<LoginResponseDto> response =
                GenericResponseDto.<LoginResponseDto>builder()
                        .response(login)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.OK);

    }

}