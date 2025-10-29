package ar.com.mycompany;

import ar.com.mycompany.dao.IUsuariosDao;
import ar.com.mycompany.entities.Roles;
import ar.com.mycompany.entities.Usuarios;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class MycompanyApplication {

	public static void main(String[] args) {
		SpringApplication.run(MycompanyApplication.class, args);
	}

	// Crea un usuario admin si la tabla está vacía
	@Bean
	CommandLineRunner seedAdmin(IUsuariosDao usuariosDao, PasswordEncoder encoder) {
		return args -> {
			if (usuariosDao.count() == 0) {
				Usuarios u = new Usuarios();
				u.setUsername("admin");
				u.setPassorig(null);
				u.setPassword(encoder.encode("admin123")); // <— CONTRASEÑA
				u.setInactivo(false);

				Roles r = new Roles();
				r.setId(1);
				r.setDescrip("ADMIN");
				r.setNivel(10);
				u.setRol(r);

				usuariosDao.save(u);
				System.out.println(">>> Usuario admin/admin123 creado");
			}
		};
	}
}
