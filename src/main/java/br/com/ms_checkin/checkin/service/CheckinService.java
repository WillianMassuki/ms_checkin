package br.com.ms_checkin.checkin.service;

import br.com.ms_checkin.checkin.model.*;
import br.com.ms_checkin.checkin.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CheckinService {

    private final ReservaRepository bookingRepo;
    private final CheckInRepository checkInRepo;
    private final AssentoRepository seatRepo;
    private final BagagemRepository baggageRepo;
    private final CartaoEmbarqueRepository boardingRepo;

    public CheckinService(ReservaRepository bookingRepo,
                          CheckInRepository checkInRepo,
                          AssentoRepository seatRepo,
                          BagagemRepository baggageRepo,
                          CartaoEmbarqueRepository boardingRepo) {
        this.bookingRepo = bookingRepo;
        this.checkInRepo = checkInRepo;
        this.seatRepo = seatRepo;
        this.baggageRepo = baggageRepo;
        this.boardingRepo = boardingRepo;
    }

    // RF19
    public CheckIn realizarCheckin(Long bookingId) {
        Reserva booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Reserva não encontrada"));

        if (booking.isCheckedIn())
            throw new RuntimeException("Check-in já realizado");

        booking.setCheckedIn(true);

        CheckIn checkIn = new CheckIn();
        //   checkIn.setReserva(booking);

        return checkInRepo.save(checkIn);
    }

    // RF21
    public CheckIn selecionarAssento(Long checkinId, String seatNumber) {
        CheckIn checkIn = checkInRepo.findById(checkinId)
                .orElseThrow(() -> new RuntimeException("CheckIn não encontrado"));

        Assento seat = seatRepo.findByNumber(seatNumber)
                .orElseThrow(() -> new RuntimeException("Assento não encontrado"));

        if (seat.isOccupied())
            throw new RuntimeException("Assento ocupado");

        seat.setOccupied(true);
        // associate selected seat with checkin
        //    checkIn.setAssento(seat);

        return checkInRepo.save(checkIn);
    }

    // RF22
    public void registrarBagagem(Long checkinId, List<Double> pesos) {
        CheckIn checkIn = checkInRepo.findById(checkinId)
                .orElseThrow(() -> new RuntimeException("CheckIn não encontrado"));

        for (Double peso : pesos) {
            Bagagem bag = new Bagagem();
            bag.setPeso(peso);
            //   bag.setCheckIn(checkIn);
            baggageRepo.save(bag);
        }
    }

    // RF20
    public CartaoEmbarque emitirBoardingPass(Long checkinId) {
        CheckIn checkIn = checkInRepo.findById(checkinId)
                .orElseThrow(() -> new RuntimeException("CheckIn não encontrado"));

        CartaoEmbarque bp = new CartaoEmbarque();
        //   bp.setCheckIn(checkIn);
        bp.setCodigo(UUID.randomUUID().toString());

        return boardingRepo.save(bp);
    }
}