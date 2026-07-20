package za.co.entelect.java_devcamp_fulfilment_service.generated.dha.api;

import za.co.entelect.java_devcamp_fulfilment_service.generated.dha.client.ApiClient;

import za.co.entelect.java_devcamp_fulfilment_service.generated.dha.model.DuplicateIDDocumentCheck;
import za.co.entelect.java_devcamp_fulfilment_service.generated.dha.model.Error;
import za.co.entelect.java_devcamp_fulfilment_service.generated.dha.model.LivingStatus;
import za.co.entelect.java_devcamp_fulfilment_service.generated.dha.model.MaritalStatusResponse;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Arrays;
import java.util.stream.Collectors;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient.ResponseSpec;
import org.springframework.web.client.RestClientResponseException;

@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.23.0")
public class DhaApi {
    private ApiClient apiClient;

    public DhaApi() {
        this(new ApiClient());
    }

    public DhaApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Determine if the citizen has a duplicate ID document issued
     * 
     * <p><b>200</b> - Expected response to a valid request
     * <p><b>401</b> - User is not authorized to access this resource
     * <p><b>0</b> - unexpected error
     * @param idNumber The national id number of the citizen whose status we want to determine
     * @return DuplicateIDDocumentCheck
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getDuplicateIdDocumentStatusByIdRequestCreation(@jakarta.annotation.Nonnull String idNumber) throws RestClientResponseException {
        Object postBody = null;
        // verify the required parameter 'idNumber' is set
        if (idNumber == null) {
            throw new RestClientResponseException("Missing the required parameter 'idNumber' when calling getDuplicateIdDocumentStatusById", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<>();

        pathParams.put("idNumber", idNumber);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearerAuth" };

        ParameterizedTypeReference<DuplicateIDDocumentCheck> localVarReturnType = new ParameterizedTypeReference<>() {};
        return apiClient.invokeAPI("/status/duplicateId/{idNumber}", HttpMethod.GET, pathParams, localVarQueryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Determine if the citizen has a duplicate ID document issued
     * 
     * <p><b>200</b> - Expected response to a valid request
     * <p><b>401</b> - User is not authorized to access this resource
     * <p><b>0</b> - unexpected error
     * @param idNumber The national id number of the citizen whose status we want to determine
     * @return DuplicateIDDocumentCheck
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public DuplicateIDDocumentCheck getDuplicateIdDocumentStatusById(@jakarta.annotation.Nonnull String idNumber) throws RestClientResponseException {
        ParameterizedTypeReference<DuplicateIDDocumentCheck> localVarReturnType = new ParameterizedTypeReference<>() {};
        return getDuplicateIdDocumentStatusByIdRequestCreation(idNumber).body(localVarReturnType);
    }

    /**
     * Determine if the citizen has a duplicate ID document issued
     * 
     * <p><b>200</b> - Expected response to a valid request
     * <p><b>401</b> - User is not authorized to access this resource
     * <p><b>0</b> - unexpected error
     * @param idNumber The national id number of the citizen whose status we want to determine
     * @return ResponseEntity&lt;DuplicateIDDocumentCheck&gt;
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<DuplicateIDDocumentCheck> getDuplicateIdDocumentStatusByIdWithHttpInfo(@jakarta.annotation.Nonnull String idNumber) throws RestClientResponseException {
        ParameterizedTypeReference<DuplicateIDDocumentCheck> localVarReturnType = new ParameterizedTypeReference<>() {};
        return getDuplicateIdDocumentStatusByIdRequestCreation(idNumber).toEntity(localVarReturnType);
    }

    /**
     * Determine if the citizen has a duplicate ID document issued
     * 
     * <p><b>200</b> - Expected response to a valid request
     * <p><b>401</b> - User is not authorized to access this resource
     * <p><b>0</b> - unexpected error
     * @param idNumber The national id number of the citizen whose status we want to determine
     * @return ResponseSpec
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getDuplicateIdDocumentStatusByIdWithResponseSpec(@jakarta.annotation.Nonnull String idNumber) throws RestClientResponseException {
        return getDuplicateIdDocumentStatusByIdRequestCreation(idNumber);
    }

    /**
     * Determine if the citizen is alive or deceased
     * 
     * <p><b>200</b> - Expected response to a valid request
     * <p><b>401</b> - User is not authorized to access this resource
     * <p><b>0</b> - unexpected error
     * @param idNumber The national id number of the citizen whose status we want to determine
     * @return LivingStatus
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getLivingStatusByIdRequestCreation(@jakarta.annotation.Nonnull String idNumber) throws RestClientResponseException {
        Object postBody = null;
        // verify the required parameter 'idNumber' is set
        if (idNumber == null) {
            throw new RestClientResponseException("Missing the required parameter 'idNumber' when calling getLivingStatusById", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<>();

        pathParams.put("idNumber", idNumber);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearerAuth" };

        ParameterizedTypeReference<LivingStatus> localVarReturnType = new ParameterizedTypeReference<>() {};
        return apiClient.invokeAPI("/status/living/{idNumber}", HttpMethod.GET, pathParams, localVarQueryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Determine if the citizen is alive or deceased
     * 
     * <p><b>200</b> - Expected response to a valid request
     * <p><b>401</b> - User is not authorized to access this resource
     * <p><b>0</b> - unexpected error
     * @param idNumber The national id number of the citizen whose status we want to determine
     * @return LivingStatus
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public LivingStatus getLivingStatusById(@jakarta.annotation.Nonnull String idNumber) throws RestClientResponseException {
        ParameterizedTypeReference<LivingStatus> localVarReturnType = new ParameterizedTypeReference<>() {};
        return getLivingStatusByIdRequestCreation(idNumber).body(localVarReturnType);
    }

    /**
     * Determine if the citizen is alive or deceased
     * 
     * <p><b>200</b> - Expected response to a valid request
     * <p><b>401</b> - User is not authorized to access this resource
     * <p><b>0</b> - unexpected error
     * @param idNumber The national id number of the citizen whose status we want to determine
     * @return ResponseEntity&lt;LivingStatus&gt;
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<LivingStatus> getLivingStatusByIdWithHttpInfo(@jakarta.annotation.Nonnull String idNumber) throws RestClientResponseException {
        ParameterizedTypeReference<LivingStatus> localVarReturnType = new ParameterizedTypeReference<>() {};
        return getLivingStatusByIdRequestCreation(idNumber).toEntity(localVarReturnType);
    }

    /**
     * Determine if the citizen is alive or deceased
     * 
     * <p><b>200</b> - Expected response to a valid request
     * <p><b>401</b> - User is not authorized to access this resource
     * <p><b>0</b> - unexpected error
     * @param idNumber The national id number of the citizen whose status we want to determine
     * @return ResponseSpec
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getLivingStatusByIdWithResponseSpec(@jakarta.annotation.Nonnull String idNumber) throws RestClientResponseException {
        return getLivingStatusByIdRequestCreation(idNumber);
    }

    /**
     * Determine the Marital Status of a citizen given that citizens ID Number
     * 
     * <p><b>200</b> - Expected response to a valid request
     * <p><b>401</b> - User is not authorized to access this resource
     * <p><b>0</b> - unexpected error
     * @param idNumber The national id number of the citizen whose status we want to determine
     * @return MaritalStatusResponse
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getMaritalStatusByIdRequestCreation(@jakarta.annotation.Nonnull String idNumber) throws RestClientResponseException {
        Object postBody = null;
        // verify the required parameter 'idNumber' is set
        if (idNumber == null) {
            throw new RestClientResponseException("Missing the required parameter 'idNumber' when calling getMaritalStatusById", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<>();

        pathParams.put("idNumber", idNumber);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearerAuth" };

        ParameterizedTypeReference<MaritalStatusResponse> localVarReturnType = new ParameterizedTypeReference<>() {};
        return apiClient.invokeAPI("/status/marital/{idNumber}", HttpMethod.GET, pathParams, localVarQueryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Determine the Marital Status of a citizen given that citizens ID Number
     * 
     * <p><b>200</b> - Expected response to a valid request
     * <p><b>401</b> - User is not authorized to access this resource
     * <p><b>0</b> - unexpected error
     * @param idNumber The national id number of the citizen whose status we want to determine
     * @return MaritalStatusResponse
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public MaritalStatusResponse getMaritalStatusById(@jakarta.annotation.Nonnull String idNumber) throws RestClientResponseException {
        ParameterizedTypeReference<MaritalStatusResponse> localVarReturnType = new ParameterizedTypeReference<>() {};
        return getMaritalStatusByIdRequestCreation(idNumber).body(localVarReturnType);
    }

    /**
     * Determine the Marital Status of a citizen given that citizens ID Number
     * 
     * <p><b>200</b> - Expected response to a valid request
     * <p><b>401</b> - User is not authorized to access this resource
     * <p><b>0</b> - unexpected error
     * @param idNumber The national id number of the citizen whose status we want to determine
     * @return ResponseEntity&lt;MaritalStatusResponse&gt;
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<MaritalStatusResponse> getMaritalStatusByIdWithHttpInfo(@jakarta.annotation.Nonnull String idNumber) throws RestClientResponseException {
        ParameterizedTypeReference<MaritalStatusResponse> localVarReturnType = new ParameterizedTypeReference<>() {};
        return getMaritalStatusByIdRequestCreation(idNumber).toEntity(localVarReturnType);
    }

    /**
     * Determine the Marital Status of a citizen given that citizens ID Number
     * 
     * <p><b>200</b> - Expected response to a valid request
     * <p><b>401</b> - User is not authorized to access this resource
     * <p><b>0</b> - unexpected error
     * @param idNumber The national id number of the citizen whose status we want to determine
     * @return ResponseSpec
     * @throws RestClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getMaritalStatusByIdWithResponseSpec(@jakarta.annotation.Nonnull String idNumber) throws RestClientResponseException {
        return getMaritalStatusByIdRequestCreation(idNumber);
    }
}
