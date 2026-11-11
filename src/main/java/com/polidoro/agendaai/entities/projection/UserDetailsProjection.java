package com.polidoro.agendaai.entities.projection;

public interface UserDetailsProjection{
	String getUsername();
    String getPassword();
    Long getRoleId();
    String getAuthority();
}
