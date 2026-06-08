package br.com.ms_checkin.checkin.controller;

import br.com.ms_checkin.checkin.model.CartaoEmbarque;
import br.com.ms_checkin.checkin.model.CheckIn;
import br.com.ms_checkin.checkin.service.CheckinService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/checkin")
public class CheckinController {

    private final CheckinService service;

    public CheckinController(CheckinService service) {
        this.service = service;
    }

    // RF19
    @PostMapping("/{bookingId}")
    public CheckIn checkin(@PathVariable Long bookingId) {
        return service.realizarCheckin(bookingId);
    }

    // RF21
    @PostMapping("/{id}/seat")
    public CheckIn seat(@PathVariable Long id, @RequestParam String seat) {
        return service.selecionarAssento(id, seat);
    }

    // RF22
    @PostMapping("/{id}/baggage")
    public void baggage(@PathVariable Long id, @RequestBody List<Double> pesos) {
        service.registrarBagagem(id, pesos);
    }

    // RF20
    @PostMapping("/{id}/boarding-pass")
    public CartaoEmbarque boarding(@PathVariable Long id) {
        return service.emitirBoardingPass(id);
    }
}