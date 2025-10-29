package ar.com.mycompany.security;

import ar.com.mycompany.dao.IUsuariosDao;
import ar.com.mycompany.entities.Usuarios;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class JpaUserDetailsService implements UserDetailsService {

    private final IUsuariosDao usuariosDao;

    public JpaUserDetailsService(IUsuariosDao usuariosDao) {
        this.usuariosDao = usuariosDao;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuarios u = usuariosDao.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));
        return new AuthUser(u);
    }
}
