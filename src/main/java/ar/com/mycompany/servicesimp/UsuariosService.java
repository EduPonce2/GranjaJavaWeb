package ar.com.mycompany.servicesimp;

import ar.com.mycompany.dao.IUsuariosDao;
import ar.com.mycompany.entities.Usuarios;
import ar.com.mycompany.services.IUsuariosService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UsuariosService implements IUsuariosService {

    private final IUsuariosDao usuariosDao;
    private final PasswordEncoder passwordEncoder;

    public UsuariosService(IUsuariosDao usuariosDao, PasswordEncoder passwordEncoder) {
        this.usuariosDao = usuariosDao;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<Usuarios> getAll() {
        return usuariosDao.findAll(Sort.by(Sort.Direction.ASC, "username"));
    }

    @Override
    public Page<Usuarios> findAll(Pageable pageable) {
        return usuariosDao.findAll(
                PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(),
                        Sort.by(Sort.Direction.ASC, "username"))
        );
    }

    // 🔴 Importante: mantenemos el nombre que tu interface histórica espera
    @Override
    public List<Usuarios> findByDescrip(String filtro) {
        return usuariosDao.findByUsernameContainingIgnoreCase(filtro);
    }

    @Override
    public Usuarios get(Integer id) {
        return usuariosDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void save(Usuarios entity) {
        // Si vino pass en claro (passorig), la encriptamos en password
        if (entity.getPassorig() != null && !entity.getPassorig().isBlank()) {
            entity.setPassword(passwordEncoder.encode(entity.getPassorig()));
        } else if (entity.getId() == null) {
            throw new IllegalArgumentException("Debes indicar una contraseña.");
        }
        usuariosDao.save(entity);
    }

    @Override
    @Transactional
    public String delete(Usuarios entity) {
        try {
            usuariosDao.delete(entity);
            return null;
        } catch (Exception e) {
            return e.getMessage();
        }
    }
}
