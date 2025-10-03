package br.com.inventarioapp_bv7
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import br.com.inventarioapp_bv7.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // 1. Declaração da variável para o ViewBinding
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 2. Infla o layout e o associa à variável 'binding'
        binding = ActivityMainBinding.inflate(layoutInflater)

        // 3. Define o conteúdo da tela usando a raiz do binding
        setContentView(binding.root)

        // 4. Configura o listener de clique para o botão de login
        binding.buttonLogin.setOnClickListener {
            // Chama a função que criaremos para validar o login
            validarLogin()
        }
    }

    private fun validarLogin() {
        // --- As credenciais corretas que você definiu ---
        val idCorreto = "1000"
        val usuarioCorreto =
            "admim" // Note que você escreveu 'admim', não 'admin'. Vou seguir o que você definiu.
        val senhaCorreta = "@dmin@123"

        // --- Pega o que o usuário digitou nos campos ---
        val usuarioDigitado = binding.editTextUserId.text.toString().trim()
        val senhaDigitada = binding.editTextPassword.text.toString().trim()

        // --- Lógica de Validação ---
        // Verifica se os campos não estão vazios
        if (usuarioDigitado.isEmpty() || senhaDigitada.isEmpty()) {
            Toast.makeText(this, "Por favor, preencha todos os campos.", Toast.LENGTH_SHORT).show()
            return
        }

        // Verifica se as credenciais estão corretas
        val isLoginValido =
            (usuarioDigitado == usuarioCorreto || usuarioDigitado == idCorreto) && (senhaDigitada == senhaCorreta)

        if (isLoginValido) {
            // Se o login estiver correto, mostra uma mensagem de sucesso
            Toast.makeText(this, "Login bem-sucedido! Bem-vindo, Admin!", Toast.LENGTH_LONG).show()
            // TODO: Futuramente, aqui navegaremos para a próxima tela do aplicativo
        } else {
            // Se o login estiver errado, mostra uma mensagem de erro
            Toast.makeText(this, "Usuário ou senha inválidos.", Toast.LENGTH_SHORT).show()
        }
    }
}