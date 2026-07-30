/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.entidade.Funcionario;
import com.mycompany.velvetstreet.modelo.dao.FuncionarioDao;
import com.mycompany.velvetstreet.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

/**
 *
 * @author breno
 */
@WebServlet(WebConstante.BASE_PATH+"/FuncionarioControlador")
public class FuncionarioControlador extends HttpServlet{
    String codigoFuncionario="", nomeFuncionario="", cargoFuncionario="",salarioFuncionario="",cpfFuncionario="",nascimentoFuncionario="", opcao="";
    Funcionario objFuncionario = new Funcionario();
    FuncionarioDao objFuncionarioDao = new FuncionarioDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            codigoFuncionario = request.getParameter("codigoFuncionario");
            nomeFuncionario = request.getParameter("nomeFuncionario");
            cargoFuncionario = request.getParameter("cargoFuncionario");
            salarioFuncionario = request.getParameter("salarioFuncionario");
            cpfFuncionario = request.getParameter("cpfFuncionario");
            nascimentoFuncionario = request.getParameter("nascimentoFuncionario");
            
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
        objFuncionario.setNomeFuncionario(nomeFuncionario);
        objFuncionario.setCargoFuncionario(cargoFuncionario);
        objFuncionario.setSalarioFuncionario(Double.valueOf(salarioFuncionario));
        objFuncionario.setCpfFuncionario(cpfFuncionario);
        objFuncionario.setNascimentoFuncionario(LocalDate.parse(nascimentoFuncionario));
        objFuncionarioDao.salvar(objFuncionario);
         request.setAttribute("mensagem","Funcionario cadastrado com sucesso");
         encaminharPagina(request, response);
    }
    
    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Funcionario> listaFuncionario = objFuncionarioDao.buscarTodosFuncionarios();
        request.setAttribute("listaFuncionario", listaFuncionario);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroFuncionario.jsp");
        dispacher.forward(request, response);
        
    }
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoFuncionario", codigoFuncionario);
        request.setAttribute("nomeFuncionario", nomeFuncionario);
        request.setAttribute("cargoFuncionario", cargoFuncionario);
        request.setAttribute("salarioFuncionario", salarioFuncionario);
        request.setAttribute("cpfFuncionario", cpfFuncionario);
        request.setAttribute("nascimentoFuncionario", nascimentoFuncionario);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }
    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objFuncionario.setCodigoFuncionario(Integer.valueOf(codigoFuncionario));
        objFuncionario.setNomeFuncionario(nomeFuncionario);
        objFuncionario.setCargoFuncionario(cargoFuncionario);
        objFuncionario.setSalarioFuncionario(Double.valueOf(salarioFuncionario));
        objFuncionario.setCpfFuncionario(cpfFuncionario);
        objFuncionario.setNascimentoFuncionario(LocalDate.parse(nascimentoFuncionario));
        
        objFuncionarioDao.alterar(objFuncionario);
        encaminharPagina(request, response);
        
    }
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoFuncionario", codigoFuncionario);
        request.setAttribute("nomeFuncionario", nomeFuncionario);
        request.setAttribute("cargoFuncionario", cargoFuncionario);
        request.setAttribute("salarioFuncionario", salarioFuncionario);
        request.setAttribute("cpfFuncionario", cpfFuncionario);
        request.setAttribute("nascimentoFuncionario", nascimentoFuncionario);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objFuncionario.setCodigoFuncionario(Integer.valueOf(codigoFuncionario));
        objFuncionarioDao.excluir(objFuncionario);
        request.setAttribute("mensagem", "Funcionario excluído com sucesso");
        encaminharPagina(request, response);
    }
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoFuncionario", "0");
        request.setAttribute("nomeFuncionario", "");
        request.setAttribute("salarioFuncionario", "");
        request.setAttribute("cargoFuncionario", "");
        request.setAttribute("cpfFuncionario", "");
        request.setAttribute("nascimentoFuncionario", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);

    }

}
