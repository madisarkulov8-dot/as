package org.example.abobus.api;


import Player.Player;
import org.example.abobus.dao.Playerdao;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/players")
public class PlayerController {

    private final Playerdao dao;

    public PlayerController(Playerdao dao) {
        this.dao = dao;
    }

    @GetMapping
    public List<Player> getAll() {
        try {
            return dao.getAllPlayers();
        } catch (SQLException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage(), e);
        }
    }

    @PostMapping
    public int create(@RequestBody Player player) {
        try {
            return dao.insertPlayer(player);
        } catch (SQLException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    e.getMessage(),
                    e
            );
        }
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        try {
            dao.deletePlayer(id);
        } catch (SQLException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    e.getMessage(),
                    e
            );
        }
    }

    @PutMapping("/{id}")
    public void updatenig(@PathVariable int id, @RequestParam String name){
        try {
            if (name != null) {
                dao.updatePLayerName(id, name);
            };
        } catch (SQLException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    e.getMessage(),
                    e
            );
        }
    }

    @PatchMapping("/{id}")
    public void update(@PathVariable int id, @RequestBody Player player){
        try {
            if (player.getName() != null) {
                dao.updatePLayerName(id, player.getName());
            };
            if (player.getSport() != null) {
                dao.updatePlayerSport(id, player.getSport());
            };
            if (player.getAge() != 0) {
                dao.updatePlayerYear(id, player.getAge());
            }
        } catch (SQLException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    e.getMessage(),
                    e
            );
        }
    }
}
