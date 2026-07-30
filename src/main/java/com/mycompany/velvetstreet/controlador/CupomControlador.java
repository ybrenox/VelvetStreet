/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.entidade.Cupom;
import com.mycompany.velvetstreet.modelo.dao.CupomDao;
import com.mycompany.velvetstreet.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author 17701408673
 */
@WebServlet(WebConstante.BASE_PATH + "/CupomControlador")
public class CupomControlador extends HttpServlet {

    String codigoCupom = "", nomeCupom = "", valorMaximo = "",
            valorMinimo = "", valorDesconto = "", dataValidade = "", opcao = "";

    Cupom objCupom = new Cupom();
    CupomDao objCupomDao = new CupomDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            opcao = request.getParameter("opcao");

            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            codigoCupom = request.getParameter("codigoCupom");
            nomeCupom = request.getParameter("nomeCupom");
            valorMaximo = request.getParameter("valorMaximo");
            valorMinimo = request.getParameter("valorMinimo");
            valorDesconto = request.getParameter("valorDesconto");
            dataValidade = request.getParameter("dataValidade");

            switch (opcao) {

                case "cadastrar":
                    cadastrar(request, response);
                    break;

                case "enviarAlterar":
                    enviarAlterar(request, response);
                    break;

                case "executarAlterar":
                    executarAlterar(request, response);
                    break;

                case "enviarExcluir":
                    enviarExcluir(request, response);
                    break;

                case "executarExcluir":
                    executarExcluir(request, response);
                    break;

                case "cancelar":
                    cancelar(request, response);
                    break;

                default:
                    throw new IllegalArgumentException("Opção inválida: " + opcao);
            }

        } catch (NumberFormatException ex) {

            response.getWriter().println("Erro: um ou mais parâmetros numéricos inválidos");

        } catch (IllegalArgumentException ex) {

            response.getWriter().println("Erro: parâmetros ausentes");

        } catch (ParseException ex) {

            response.getWriter().println("Erro ao converter data");

        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, ParseException {

        objCupom.setNomeCupom(nomeCupom);
        objCupom.setValorMaximo(Double.parseDouble(valorMaximo));
        objCupom.setValorMinimo(Double.parseDouble(valorMinimo));
        objCupom.setValorDesconto(Double.parseDouble(valorDesconto));
        objCupom.setDataValidade(LocalDate.parse(dataValidade));

        objCupomDao.salvar(objCupom);

        request.setAttribute("mensagem", "Cupom cadastrado com sucesso");

        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Cupom> listaCupom = objCupomDao.buscarTodosCupoms();

        request.setAttribute("listaCupom", listaCupom);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroCupom.jsp");

        dispatcher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("codigoCupom", codigoCupom);
        request.setAttribute("nomeCupom", nomeCupom);
        request.setAttribute("valorMaximo", valorMaximo);
        request.setAttribute("valorMinimo", valorMinimo);
        request.setAttribute("valorDesconto", valorDesconto);
        request.setAttribute("dataValidade", dataValidade);

        request.setAttribute("opcao", "executarAlterar");

        request.setAttribute("mensagem", "Edite os dados e clique em salvar");

        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, ParseException {

        objCupom.setCodigoCupom(Integer.valueOf(codigoCupom));
        objCupom.setNomeCupom(nomeCupom);
        objCupom.setValorMaximo(Double.parseDouble(valorMaximo));
        objCupom.setValorMinimo(Double.parseDouble(valorMinimo));
        objCupom.setValorDesconto(Double.parseDouble(valorDesconto));
        objCupom.setDataValidade(LocalDate.parse(dataValidade));

        objCupomDao.alterar(objCupom);

        request.setAttribute("mensagem", "Cupom alterado com sucesso");

        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoCupom", codigoCupom);
        request.setAttribute("nomeCupom", nomeCupom);
        request.setAttribute("valorMaximo", valorMaximo);
        request.setAttribute("valorMinimo", valorMinimo);
        request.setAttribute("valorDesconto", valorDesconto);
        request.setAttribute("dataValidade", dataValidade);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objCupom.setCodigoCupom(Integer.valueOf(codigoCupom));
        objCupomDao.excluir(objCupom);
        request.setAttribute("mensagem", "Cupom excluído com sucesso");
        encaminharPagina(request, response);
    }


    protected void cancelar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("codigoCupom", "0");
        request.setAttribute("nomeCupom", "");
        request.setAttribute("valorMaximo", "");
        request.setAttribute("valorMinimo", "");
        request.setAttribute("valorDesconto", "");
        request.setAttribute("dataValidade", "");

        request.setAttribute("opcao", "cadastrar");

        encaminharPagina(request, response);
    }
}
