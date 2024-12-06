package org.comit.diamond_cake.services;

import lombok.RequiredArgsConstructor;
import org.comit.diamond_cake.dto.CakeDto;
import org.comit.diamond_cake.dto.NewCakeDto;
import org.comit.diamond_cake.dto.UpdateCakeDto;
import org.comit.diamond_cake.entities.Cake;
import org.comit.diamond_cake.exceptions.RestException;
import org.comit.diamond_cake.repositories.CakesRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 2024-12-04
 * diamond-cake
 *
 * @author Iryna Sainozhenko
 */

@RequiredArgsConstructor
@Service
public class CakesService {

    private final CakesRepository cakesRepository;


    public CakeDto addCake(NewCakeDto newCake) {
        Cake cake = Cake.builder()
                .name(newCake.getName())
                .description(newCake.getDescription())
                .price(newCake.getPrice())
                .type(Cake.Type.valueOf(newCake.getType()))
                .build();

        cakesRepository.save(cake);
        return CakeDto.from(cake);
    }


    public List<CakeDto> getCakes() {
        List<Cake> cakes = cakesRepository.findAll();
        return CakeDto.from(cakes);
    }

    public CakeDto getCake(Long cakeId) {
        Cake cake = cakesRepository.findById(cakeId)
                .orElseThrow(() -> new RestException(HttpStatus.NOT_FOUND, "Cake with id <" + cakeId + "> not found"));
        return CakeDto.from(cake);
    }

    public CakeDto updateCake(Long cakeId, UpdateCakeDto updateCake) {
        Cake cake = cakesRepository.findById(cakeId)
                .orElseThrow(() -> new RestException(HttpStatus.NOT_FOUND, "Cake with id <" + cakeId + "> not found"));

        cake.setName(updateCake.getName());
        cake.setDescription(updateCake.getDescription());
        cake.setPrice(updateCake.getPrice());
        cake.setType(Cake.Type.valueOf(updateCake.getType()));

        cakesRepository.save(cake);

        return CakeDto.from(cake);
    }
    public CakeDto deleteCake(Long cakeId) {
        Cake cake = cakesRepository.findById(cakeId)
                .orElseThrow(() -> new RestException(HttpStatus.NOT_FOUND, "Cake with id <" + cakeId + "> not found"));

        cakesRepository.delete(cake);
        return CakeDto.from(cake);
    }
}

