package com.example.mobilesafespend.view;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mobilesafespend.R;
import com.example.mobilesafespend.login.Usuario;
import com.example.mobilesafespend.login.UsuarioController;

public class CadastroActivity extends AppCompatActivity {

    private EditText nome, email, dataNasc, nacionalidade, senha, confSenha;
    private CheckBox feminino, masculino, naoInformar;
    private Button cadastrar;
    private UsuarioController usuarioController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        nome = findViewById(R.id.nome);
        email = findViewById(R.id.email);
        dataNasc = findViewById(R.id.data_nasc);
        nacionalidade = findViewById(R.id.nacionalidade);
        senha = findViewById(R.id.senha);
        confSenha = findViewById(R.id.conf_senha);

        feminino = findViewById(R.id.Feminino);
        masculino = findViewById(R.id.Masculino);
        naoInformar = findViewById(R.id.NaoInformar);

        cadastrar = findViewById(R.id.cadastrar);

        // Controller
        usuarioController = new UsuarioController(this);

        cadastrar.setOnClickListener(v -> {
            String nomeTxt = nome.getText().toString();
            String emailTxt = email.getText().toString();
            String dataNascTxt = dataNasc.getText().toString();
            String nacionalidadeTxt = nacionalidade.getText().toString();
            String senhaTxt = senha.getText().toString();
            String confSenhaTxt = confSenha.getText().toString();


            String genero = "";
            if (feminino.isChecked()) genero = "Feminino";
            else if (masculino.isChecked()) genero = "Masculino";
            else if (naoInformar.isChecked()) genero = "Prefiro não informar";


            if (nomeTxt.isEmpty() || emailTxt.isEmpty() || senhaTxt.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos obrigatórios!", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!senhaTxt.equals(confSenhaTxt)) {
                Toast.makeText(this, "As senhas não conferem!", Toast.LENGTH_SHORT).show();
                return;
            }
            if (usuarioController.checkUser(emailTxt)) {
                Toast.makeText(this, "Usuário já existe!", Toast.LENGTH_SHORT).show();
                return;
            }


            Usuario usuario = new Usuario();
            usuario.setUserNome(nomeTxt);
            usuario.setUserEmail(emailTxt);
            usuario.setPassword(senhaTxt);


            if (usuarioController.incluir(usuario)) {
                Toast.makeText(this, "Cadastro realizado com sucesso!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Erro ao cadastrar usuário!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}


