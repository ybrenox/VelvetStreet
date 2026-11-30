/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.entidade.Cidade;
import com.mycompany.velvetstreet.entidade.Endereco;
import com.mycompany.velvetstreet.modelo.dao.CidadeDao;
import com.mycompany.velvetstreet.modelo.dao.EnderecoDao;
import com.mycompany.velvetstreet.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH+"/EnderecoControlador")
public class EnderecoControlador extends HttpServlet{
    String codigoEndereco="", rua="", numero="", bairro="", cidadeEndereco="", opcao="";
    Endereco objEndereco= new Endereco();
    EnderecoDao objEnderecoDao = new EnderecoDao();
    CidadeDao objCidadeDao = new CidadeDao();
    

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            codigoEndereco = request.getParameter("codigoEndereco");
            rua = request.getParameter("rua");
            numero = request.getParameter("numero");
            bairro = request.getParameter("bairro");
            cidadeEndereco = request.getParameter("cidadeEndereco");
            
            switch(opcao){
                case "cadastrar": 
                    cadastrar(request,response);
                    break;
                case "enviarAlterar":
                    enviarAlterar(request,response);
                    break;
                case "executarAlterar":
                    executarAlterar(request,response);
                    break;
                    case "enviarExcluir":
                    enviarExcluir(request,response);
                    break;
                case "executarExcluir":
                    executarExcluir(request,response);
                    break;
                case "cancelar":
                    cancelar(request,response);
                default:
                    throw new IllegalArgumentException("opcao inválida: "+opcao);
            }
        }catch(NumberFormatException ex){//lida com os erros de conversão numérica
            response.getWriter().println("Erro: um ou mais parêmetrso não são válidos");
        }catch (IllegalArgumentException ex){// lida com erro de parêmetros ausentes
            response.getWriter().println("Erro um ou mais parâmetros ausentes");
        }
    }
    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objEndereco.setRua(rua);
        objEndereco.setNumero(numero);
        objEndereco.setBairro(bairro);
        objEndereco.getCidade().setCodigoCidade(Integer.valueOf(cidadeEndereco));
        objEnderecoDao.salvar(objEndereco);
         request.setAttribute("mensagem","Endereco cadastrado com sucesso");
         encaminharPagina(request, response);


}
    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Endereco> listaEndereco = objEnderecoDao.buscarTodosEnderecos();
        request.setAttribute("listaEndereco", listaEndereco);
        
        List<Cidade> listaCidade = objCidadeDao.buscarTodasCidades();
        request.setAttribute("listaCidade", listaCidade);
        
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroEndereco.jsp");
        dispacher.forward(request, response);
        
    }
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoEndereco", codigoEndereco);
        request.setAttribute("rua", rua);
        request.setAttribute("numero", numero);
        request.setAttribute("bairro", bairro);
        request.setAttribute("cidadeEndereco", cidadeEndereco);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }
    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objEndereco.setCodigoEndereco(Integer.valueOf(codigoEndereco));
        objEndereco.setRua(rua);
        objEndereco.setNumero(numero);
        objEndereco.setBairro(bairro);
        objEndereco.getCidade().setCodigoCidade(Integer.valueOf(cidadeEndereco));
        objEnderecoDao.alterar(objEndereco);
        encaminharPagina(request, response);
        
    }
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoEndereco", codigoEndereco);
        request.setAttribute("rua", rua);
        request.setAttribute("numero", numero);
        request.setAttribute("bairro", bairro);
        request.setAttribute("cidadeEndereco", cidadeEndereco);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objEndereco.setCodigoEndereco(Integer.valueOf(codigoEndereco));
        objEnderecoDao.excluir(objEndereco);
        request.setAttribute("mensagem", "Endereco excluído com sucesso");
        encaminharPagina(request, response);
    }
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoEndereco", "");
        request.setAttribute("rua", "");
        request.setAttribute("numero", "");
        request.setAttribute("bairro", "");
        request.setAttribute("cidadeEndereco", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);

    }
    
    
}
