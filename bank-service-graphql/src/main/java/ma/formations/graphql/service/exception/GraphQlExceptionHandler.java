package ma.formations.graphql.service.exception;

import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;
import org.springframework.graphql.execution.DataFetcherExceptionResolverAdapter;
import org.springframework.stereotype.Component;

@Component
public class GraphQlExceptionHandler extends DataFetcherExceptionResolverAdapter {

    /**
     * Nouvelle version : la classe parent n'a plus de méthode à overrider.
     * On fournit juste notre logique et Spring l’utilise automatiquement.
     */
    protected GraphQLError resolveToSingleError(Throwable ex) {

        // Erreur métier (BusinessException)
        if (ex instanceof BusinessException be) {
            return GraphqlErrorBuilder.newError()
                    .message("Business Error: " + be.getMessage())
                    .build();
        }

        // Erreur générique
        return GraphqlErrorBuilder.newError()
                .message("Internal Server Error: " + ex.getMessage())
                .build();
    }
}
