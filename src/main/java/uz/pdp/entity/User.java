package uz.pdp.entity;

import java.util.UUID;

public record User(UUID id, String username, String password, String role) {

}
