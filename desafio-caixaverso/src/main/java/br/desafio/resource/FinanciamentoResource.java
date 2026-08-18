package br.desafio.resource;

import br.desafio.dto.SimulacaoFinanciamentoRequest;
import br.desafio.dto.SimulacaoFinanciamentoResponse;
import br.desafio.entity.SimulacaoFinanciamento;
import br.desafio.mapper.SimulacaoFinanciamentoMapper;
import br.desafio.service.FinanciamentoService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;


@Path("/api/v1/financiamento/simulador")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name="Financiamento",description = "API de simulador de financiamento.")
public class FinanciamentoResource {

    @Inject
    FinanciamentoService service;

    @Inject
    SimulacaoFinanciamentoMapper mapper;

    @POST
    @Operation(summary = "Cria uma nova simulação de financiamento.")
    @APIResponses(value={
            @APIResponse(
                    responseCode = "201",
                    description = "Simulação criada com sucesso.",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = SimulacaoFinanciamentoResponse.class))
            ),

            @APIResponse(
                    responseCode = "400",
                    description = "Erro de validação no payload."
            )

    })
    public Response criaSimulacao(SimulacaoFinanciamentoRequest request){

        SimulacaoFinanciamento simulacaoFinanciamento = service.criaSimulacao(request);

        SimulacaoFinanciamentoResponse response = mapper.toDtoResponse(simulacaoFinanciamento);

        return Response.status(Response.Status.CREATED).entity(response).build();

    }



    @GET
    @Path("/{id}")
    @Operation(summary = "Consulta uma simulação de financiamento.")
    @APIResponses(value={
            @APIResponse(
                    responseCode = "200",
                    description = "Simulação encontrada com sucesso.",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = SimulacaoFinanciamentoResponse.class))
            ),

            @APIResponse(
                    responseCode = "404",
                    description = "Simulação não encontrada."
            )

    })
    public Response consultaSimulacao(@PathParam("id") Long id){

        SimulacaoFinanciamento simulacaoFinanciamento = service.consultaSimulacao(id);

        SimulacaoFinanciamentoResponse response = mapper.toDtoResponse(simulacaoFinanciamento);

        return Response.ok(response).build();

    }
}
