import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class UserService {
    private final List<User> usuarios = new ArrayList<>();
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public boolean cadastrarUsuario(String nome, String email, String cpf) {
        if (!emailValido(email) || cpfDuplicado(cpf)) {
            return false;
        }

        usuarios.add(new User(nome, email, cpf));
        return true;
    }

    public List<User> listarUsuarios() {
        return new ArrayList<>(usuarios);
    }

    public boolean atualizarUsuario(String cpf, String novoNome, String novoEmail) {
        if (!emailValido(novoEmail)) {
            return false;
        }

        User usuario = buscarPorCpf(cpf);
        if (usuario == null) {
            return false;
        }

        usuario.setNome(novoNome);
        usuario.setEmail(novoEmail);
        return true;
    }

    public boolean removerUsuario(String cpf) {
        User usuario = buscarPorCpf(cpf);
        if (usuario == null) {
            return false;
        }

        usuarios.remove(usuario);
        return true;
    }

    public User buscarPorCpf(String cpf) {
        for (User usuario : usuarios) {
            if (usuario.getCpf().equals(cpf)) {
                return usuario;
            }
        }
        return null;
    }

    public boolean emailValido(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    public boolean cpfDuplicado(String cpf) {
        return buscarPorCpf(cpf) != null;
    }
}
