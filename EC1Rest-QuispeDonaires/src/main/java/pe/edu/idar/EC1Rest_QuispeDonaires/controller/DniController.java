package pe.edu.idar.EC1Rest_QuispeDonaires.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.idar.EC1Rest_QuispeDonaires.dto.DniDto;
import pe.edu.idar.EC1Rest_QuispeDonaires.service.FundamentosService;

@RestController
@RequestMapping("/api/v1/dni")
public class DniController {

    private final FundamentosService fundamentosService;

    public DniController(FundamentosService fundamentosService) {
        this.fundamentosService = fundamentosService;
    }

    // localhost:8055/api/v1/dni/verificar?anioNacimiento=2007
    @GetMapping("/verificar")
    public ResponseEntity<DniDto> verificarDni(
            @RequestParam Integer anioNacimiento) {

        DniDto dniDto = new DniDto();
        dniDto.setAnioNacimiento(anioNacimiento);
        dniDto.setResultado(
                fundamentosService.verificarDni(anioNacimiento)
        );

        return ResponseEntity.ok(dniDto);
    }
}
