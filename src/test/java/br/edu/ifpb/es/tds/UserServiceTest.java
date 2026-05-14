package br.edu.ifpb.es.tds;

import java.util.Date;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class UserServiceTest {

	private UserService us;
	
	private UserDAO mockUserDAO;
	
	@BeforeEach
	public void setUp() {
		mockUserDAO = mock(UserDAO.class);
		us = new UserService(mockUserDAO);
	}
	
	@Test
	public void recuperarUsuarioPeloIdUsuarioExistente() {
		
		// preparar
		Integer id = 0;
		User user = new User();
		user.setId(id);
		user.setEmail("joao@gmail.com");
		user.setFirstName("João");
		user.setLastName("Francisco");
		user.setBirthday(new Date());
		
		when(mockUserDAO.getByID(id)).thenReturn(user);
		
		// exercitar o código
		User retorno = us.getByID(id);
		
		// checar resultado
		assertEquals(user, retorno, "Usuário diferente do esperado.");
	}
	
	@Test
	public void recuperarUsuarioPeloIdUsuarioInexistente() {
		// preparar
		int userId = 0;
		when(mockUserDAO.getByID(userId)).thenReturn(null);
		
		// exercitar o código
		User user = us.getByID(userId);

		// checar resultado
		assertNull(user, "Resultado deveria ser nulo.");
	}

	@Test
	public void salvarUsuarioNulo() {
		// preparar
		User user = null;

		// exercitar o código
		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
			us.save(user);
		});

		// checar resultado
		assertEquals("Parâmetro 'user' não pode ser nulo.", exception.getMessage(), "Mensagem de erro diferente do esperado no cenário de parâmetro nulo.");
	}

	@Test
	public void salvarUsuarioEmailNulo() {
		// preparar
		User user = new User();
		user.setBirthday(new Date());
		user.setEmail(null);
		user.setFirstName("João");
		user.setLastName("Neto");

		// exercitar o código
		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
			us.save(user);
		});

		// checar resultado
		assertEquals("Parâmetro 'email' não pode ser nulo e nem vazio.", exception.getMessage(), "Mensagem de erro diferente do esperado no cenário de email nulo.");
	}

	@Test
	public void salvarUsuarioEmailVazio() {
		// preparar
		User user = new User();
		user.setBirthday(new Date());
		user.setEmail("");
		user.setFirstName("João");
		user.setLastName("Neto");

		// exercitar o código
		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
			us.save(user);
		});

		// checar resultado
		assertEquals("Parâmetro 'email' não pode ser nulo e nem vazio.", exception.getMessage(), "Mensagem de erro diferente do esperado no cenário de email vazio.");
	}

	@Test
	public void salvarUsuarioEmailComEspacosEmBranco() {
		// preparar
		User user = new User();
		user.setBirthday(new Date());
		user.setEmail("   ");
		user.setFirstName("João");
		user.setLastName("Neto");

		// exercitar o código
		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
			us.save(user);
		});

		// checar resultado
		assertEquals("Parâmetro 'email' não pode ser nulo e nem vazio.", exception.getMessage(), "Mensagem de erro diferente do esperado no cenário de email com espaços em branco apenas.");
	}
}
