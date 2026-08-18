package br.desafio.exception;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;


@Provider
public class GlobalExceptionHandler implements ExceptionMapper<Exception> {

    private Response montarMensagemRetorno(Response.Status status, String mensagem) {

        Map<String,String> erro = new HashMap<>();
        erro.put("tipoRetorno","Erro");
        erro.put("status",status.getStatusCode()+"");
        erro.put("dataRequisicao", LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        erro.put("mensagem",mensagem);

        return Response.status(status).entity(erro).build();
    }

    @Override
    public Response toResponse(Exception exception) {
        if (exception instanceof ParametroInvalidoException) {
            return montarMensagemRetorno(Response.Status.BAD_REQUEST, exception.getMessage());
        }

        if (exception instanceof EntradaInvalidaException) {
            return montarMensagemRetorno(Response.Status.BAD_REQUEST, exception.getMessage());
        }

        if (exception instanceof SimulacaoNaoEncontradaException) {
            return montarMensagemRetorno(Response.Status.NOT_FOUND, exception.getMessage());
        }

        return montarMensagemRetorno(Response.Status.INTERNAL_SERVER_ERROR, "Erro inesperado. Contate o administrador.");



    }
}
