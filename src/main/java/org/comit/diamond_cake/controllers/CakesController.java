package org.comit.diamond_cake.controllers;

import lombok.RequiredArgsConstructor;
import org.comit.diamond_cake.controllers.api.CakesApi;
import org.comit.diamond_cake.dto.CakeDto;
import org.comit.diamond_cake.dto.NewCakeDto;
import org.comit.diamond_cake.dto.UpdateCakeDto;
import org.comit.diamond_cake.services.CakesService;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 2024-12-04
 * diamond-cake
 *
 * @author Iryna Sainozhenko
 */

@RequiredArgsConstructor
@RestController
public class CakesController implements CakesApi {

    private final CakesService cakesService;

    @Override
    public CakeDto addCake(NewCakeDto newCake) {
        return cakesService.addCake(newCake);
    }

    @Override
    public List<CakeDto> getCakes() {
        return cakesService.getCakes();
    }

    @Override
    public CakeDto getCake(Long cakeId) {
        return cakesService.getCake(cakeId);
    }

    @Override
    public CakeDto updateCake(Long cakeId, UpdateCakeDto updateCake) {
        return cakesService.updateCake(cakeId, updateCake);
    }

    @Override
    public CakeDto deleteCake(Long cakeId) {
        return cakesService.deleteCake(cakeId);
    }
}
