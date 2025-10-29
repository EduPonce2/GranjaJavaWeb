package ar.com.mycompany.security;

import ar.com.mycompany.entities.Roles;
import ar.com.mycompany.entities.Usuarios;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class AuthUser implements UserDetails {

    private final Usuarios u;

    public AuthUser(Usuarios u) {
        this.u = u;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Tu modelo tiene un único rol en Usuarios.rol (campo descrip)
        Roles rol = u.getRol();
        if (rol == null || rol.getDescrip() == null) {
            return List.of();
        }
        String nombre = rol.getDescrip().trim().toUpperCase();
        if (!nombre.startsWith("ROLE_")) {
            nombre = "ROLE_" + nombre;
        }
        return List.of(new SimpleGrantedAuthority(nombre));
    }

    @Override public String getPassword() { return u.getPassword(); }
    @Override public String getUsername() { return u.getUsername(); }

    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return u.getInactivo() == null || !u.getInactivo(); }

    public Usuarios getDomainUser() { return u; }
}
