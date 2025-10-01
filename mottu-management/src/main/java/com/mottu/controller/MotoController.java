package com.mottu.controller;

import com.mottu.entity.Moto;
import com.mottu.service.MotoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@Controller
@RequestMapping("/motos")
public class MotoController {

    @Autowired
    private MotoService motoService;

    @GetMapping
    public String listarMotos(Model model) {
        model.addAttribute("motos", motoService.findAll());
        return "motos/listar";
    }

    @GetMapping("/nova")
    public String mostrarFormularioNova(Moto moto, Model model) {
        model.addAttribute("moto", moto);
        model.addAttribute("statusValues", Moto.StatusMoto.values());
        model.addAttribute("localizacaoValues", Moto.LocalizacaoMoto.values());
        return "motos/form";
    }

    @PostMapping("/salvar")
    public String salvarMoto(@Valid @ModelAttribute Moto moto, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("statusValues", Moto.StatusMoto.values());
            model.addAttribute("localizacaoValues", Moto.LocalizacaoMoto.values());
            return "motos/form";
        }

        if (moto.getId() == null && motoService.placaExists(moto.getPlaca())) {
            result.rejectValue("placa", "error.placa", "Placa já cadastrada");
            model.addAttribute("statusValues", Moto.StatusMoto.values());
            model.addAttribute("localizacaoValues", Moto.LocalizacaoMoto.values());
            return "motos/form";
        }

        motoService.save(moto);
        return "redirect:/motos";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Optional<Moto> moto = motoService.findById(id);
        if (moto.isEmpty()) {
            return "redirect:/motos";
        }

        model.addAttribute("moto", moto.get());
        model.addAttribute("statusValues", Moto.StatusMoto.values());
        model.addAttribute("localizacaoValues", Moto.LocalizacaoMoto.values());
        return "motos/form";
    }

    @GetMapping("/excluir/{id}")
    public String excluirMoto(@PathVariable Long id) {
        motoService.deleteById(id);
        return "redirect:/motos";
    }
}
