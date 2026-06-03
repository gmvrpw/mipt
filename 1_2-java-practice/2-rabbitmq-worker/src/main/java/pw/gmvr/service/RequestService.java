package pw.gmvr.service;

import org.springframework.stereotype.Service;
import pw.gmvr.dto.ProblemDto;

import java.util.concurrent.ThreadLocalRandom;
import java.util.logging.Level;
import java.util.logging.Logger;

@Service
public class RequestService {
    Logger logger = Logger.getLogger(RequestService.class.getName());

    final int minProcessTime = 5000;
    final int maxProcessTime = 60000;
    public ProblemDto solveProblem(ProblemDto problemDto) {
        logger.log(Level.INFO, "(Проблема " + problemDto.getId() + ") Проблема решается...");

        // Некоторая логика, занимающая значительное время
        int processingTime = ThreadLocalRandom.current().nextInt(minProcessTime, maxProcessTime + 1);

        try {
            Thread.sleep(processingTime);
            problemDto.solution = "Очередное гениальное решение";

            logger.log(Level.INFO, "(Проблема " + problemDto.getId() + ") Проблема решена! Затраченное время: " + processingTime + "мс");

            return problemDto;
        } catch (InterruptedException exception) {
            problemDto.solution = "Не удалось решить поблему (проблема слишком сложная?)";

            logger.log(Level.WARNING, "(Проблема " + problemDto.getId() + ") Не удалось решить проблему!");

            return problemDto;
        }
    }
}
