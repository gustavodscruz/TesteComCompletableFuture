import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public class Main {
    static void main() {
        CompletableFuture<ApiResponse> future = obterResultado()
                .thenCompose(resultado -> {
                    System.out.printf("Resultado recebido: %d%n", resultado.getNroProposta());

                    if (resultado.getNroProposta() < 1) {
                        return CompletableFuture.completedFuture(
                                new ApiResponse("API não chamada")
                        );
                    }

                    return chamarApiExterna();

                });

        System.out.println("Fluxo principal continua...");

        System.out.println("Peido");


        ApiResponse response = future.join();

        System.out.printf("Resposta final: %s", response.getMensagem());
    }


    static CompletableFuture<Resultado> obterResultado() {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("Obtendo resultado...");
            return new Resultado(2);
        });
    }

    static CompletableFuture<ApiResponse> chamarApiExterna() {
        return CompletableFuture.supplyAsync(() -> {
            dormir(3);
            System.out.println("Chamando API...");
            return new ApiResponse("Sucesso...");
        });
    }

    static void dormir(int segundos) {
        try {
            TimeUnit.SECONDS.sleep(segundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}

class Resultado {
    private final int nroProposta;

    Resultado(int nroProposta) {
        this.nroProposta = nroProposta;
    }

    public int getNroProposta() {
        return nroProposta;
    }

}

class ApiResponse {
    private final String mensagem;

    ApiResponse(String mensagem) {
        this.mensagem = mensagem;
    }

    public String getMensagem() {
        return mensagem;
    }
}
