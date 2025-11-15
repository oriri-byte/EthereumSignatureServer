package com.example.demo.service.blockchain.smartContract;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.web3j.abi.EventEncoder;
import org.web3j.abi.TypeReference;
import org.web3j.abi.datatypes.Address;
import org.web3j.abi.datatypes.Event;
import org.web3j.abi.datatypes.Function;
import org.web3j.abi.datatypes.Type;
import org.web3j.abi.datatypes.Utf8String;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.DefaultBlockParameter;
import org.web3j.protocol.core.RemoteCall;
import org.web3j.protocol.core.RemoteFunctionCall;
import org.web3j.protocol.core.methods.request.EthFilter;
import org.web3j.protocol.core.methods.response.BaseEventResponse;
import org.web3j.protocol.core.methods.response.Log;
import org.web3j.protocol.core.methods.response.TransactionReceipt;
import org.web3j.tx.Contract;
import org.web3j.tx.TransactionManager;
import org.web3j.tx.gas.ContractGasProvider;

import io.reactivex.Flowable;

/**
 * <p>Auto generated code.
 * <p><strong>Do not modify!</strong>
 * <p>Please use the <a href="https://docs.web3j.io/command_line.html">web3j command line tools</a>,
 * or the org.web3j.codegen.SolidityFunctionWrapperGenerator in the 
 * <a href="https://github.com/LFDT-web3j/web3j/tree/main/codegen">codegen module</a> to update.
 *
 * <p>Generated with web3j version 1.7.0.
 */
@SuppressWarnings("rawtypes")
public class AddressBook extends Contract {
    public static final String BINARY = "6080604052348015600e575f5ffd5b50610a978061001c5f395ff3fe608060405234801561000f575f5ffd5b506004361061003f575f3560e01c80630599c28414610043578063461a44781461005f578063b190e3ab1461008f575b5f5ffd5b61005d600480360381019061005891906106d0565b6100ab565b005b610079600480360381019061007491906106d0565b610360565b6040516100869190610756565b60405180910390f35b6100a960048036038101906100a491906106d0565b6103e2565b005b5f5f826040516100bb91906107c1565b908152602001604051809103902090505f82511161010e576040517f08c379a000000000000000000000000000000000000000000000000000000000815260040161010590610831565b60405180910390fd5b5f1515815f0160159054906101000a900460ff161515036102005733815f015f6101000a81548173ffffffffffffffffffffffffffffffffffffffff021916908373ffffffffffffffffffffffffffffffffffffffff1602179055506001815f0160146101000a81548160ff0219169083151502179055506001815f0160156101000a81548160ff0219169083151502179055503373ffffffffffffffffffffffffffffffffffffffff16826040516101c791906107c1565b60405180910390207fe55fc38f35e7a2ea9ec44794471afb1816b1f9856690b10a12457267b280995760405160405180910390a361035c565b5f1515815f0160149054906101000a900460ff16151514610256576040517f08c379a000000000000000000000000000000000000000000000000000000000815260040161024d90610899565b60405180910390fd5b3373ffffffffffffffffffffffffffffffffffffffff16815f015f9054906101000a900473ffffffffffffffffffffffffffffffffffffffff1673ffffffffffffffffffffffffffffffffffffffff16146102e6576040517f08c379a00000000000000000000000000000000000000000000000000000000081526004016102dd90610927565b60405180910390fd5b6001815f0160146101000a81548160ff0219169083151502179055503373ffffffffffffffffffffffffffffffffffffffff168260405161032791906107c1565b60405180910390207fe55fc38f35e7a2ea9ec44794471afb1816b1f9856690b10a12457267b280995760405160405180910390a35b5050565b5f5f8260405161037091906107c1565b90815260200160405180910390205f0160149054906101000a900460ff16156103d9575f826040516103a291906107c1565b90815260200160405180910390205f015f9054906101000a900473ffffffffffffffffffffffffffffffffffffffff1690506103dd565b5f90505b919050565b5f5f826040516103f291906107c1565b9081526020016040518091039020905060011515815f0160149054906101000a900460ff16151514610459576040517f08c379a0000000000000000000000000000000000000000000000000000000008152600401610450906109b5565b60405180910390fd5b3373ffffffffffffffffffffffffffffffffffffffff16815f015f9054906101000a900473ffffffffffffffffffffffffffffffffffffffff1673ffffffffffffffffffffffffffffffffffffffff16146104e9576040517f08c379a00000000000000000000000000000000000000000000000000000000081526004016104e090610a43565b60405180910390fd5b5f815f0160146101000a81548160ff021916908315150217905550805f015f9054906101000a900473ffffffffffffffffffffffffffffffffffffffff1673ffffffffffffffffffffffffffffffffffffffff168260405161054b91906107c1565b60405180910390207ffa5f84c9fcff78916681f10b797a01573c908ebb1ed1902fb2942cc64f7a0ab560405160405180910390a35050565b5f604051905090565b5f5ffd5b5f5ffd5b5f5ffd5b5f5ffd5b5f601f19601f8301169050919050565b7f4e487b71000000000000000000000000000000000000000000000000000000005f52604160045260245ffd5b6105e28261059c565b810181811067ffffffffffffffff82111715610601576106006105ac565b5b80604052505050565b5f610613610583565b905061061f82826105d9565b919050565b5f67ffffffffffffffff82111561063e5761063d6105ac565b5b6106478261059c565b9050602081019050919050565b828183375f83830152505050565b5f61067461066f84610624565b61060a565b9050828152602081018484840111156106905761068f610598565b5b61069b848285610654565b509392505050565b5f82601f8301126106b7576106b6610594565b5b81356106c7848260208601610662565b91505092915050565b5f602082840312156106e5576106e461058c565b5b5f82013567ffffffffffffffff81111561070257610701610590565b5b61070e848285016106a3565b91505092915050565b5f73ffffffffffffffffffffffffffffffffffffffff82169050919050565b5f61074082610717565b9050919050565b61075081610736565b82525050565b5f6020820190506107695f830184610747565b92915050565b5f81519050919050565b5f81905092915050565b8281835e5f83830152505050565b5f61079b8261076f565b6107a58185610779565b93506107b5818560208601610783565b80840191505092915050565b5f6107cc8284610791565b915081905092915050565b5f82825260208201905092915050565b7f4e616d652063616e6e6f7420626520656d7074790000000000000000000000005f82015250565b5f61081b6014836107d7565b9150610826826107e7565b602082019050919050565b5f6020820190508181035f8301526108488161080f565b9050919050565b7f54686973206e616d6520697320616c72656164792061637469766500000000005f82015250565b5f610883601b836107d7565b915061088e8261084f565b602082019050919050565b5f6020820190508181035f8301526108b081610877565b9050919050565b7f596f7520617265206e6f7420746865206f776e65722c2063616e6e6f742072655f8201527f6163746976650000000000000000000000000000000000000000000000000000602082015250565b5f6109116026836107d7565b915061091c826108b7565b604082019050919050565b5f6020820190508181035f83015261093e81610905565b9050919050565b7f54686973206e616d65206973206e6f742072656769737465726564206f7220615f8201527f6c726561647920636c6561726564000000000000000000000000000000000000602082015250565b5f61099f602e836107d7565b91506109aa82610945565b604082019050919050565b5f6020820190508181035f8301526109cc81610993565b9050919050565b7f596f7520617265206e6f7420746865206f776e6572206f66207468697320656e5f8201527f7472790000000000000000000000000000000000000000000000000000000000602082015250565b5f610a2d6023836107d7565b9150610a38826109d3565b604082019050919050565b5f6020820190508181035f830152610a5a81610a21565b905091905056fea26469706673582212204a2a9cac61690c2541613b400b2e9ace4d925d3e7528a1695dc2f96187cbed8164736f6c634300081e0033";

    private static String librariesLinkedBinary;

    public static final String FUNC_CLEARADDRESS = "clearAddress";

    public static final String FUNC_SETADDRESS = "setAddress";

    public static final String FUNC_RESOLVE = "resolve";

    public static final Event NAMECLEARED_EVENT = new Event("NameCleared", 
            Arrays.<TypeReference<?>>asList(new TypeReference<Utf8String>(true) {}, new TypeReference<Address>(true) {}));
    ;

    public static final Event NAMESET_EVENT = new Event("NameSet", 
            Arrays.<TypeReference<?>>asList(new TypeReference<Utf8String>(true) {}, new TypeReference<Address>(true) {}));
    ;

    @Deprecated
    protected AddressBook(String contractAddress, Web3j web3j, Credentials credentials,
            BigInteger gasPrice, BigInteger gasLimit) {
        super(BINARY, contractAddress, web3j, credentials, gasPrice, gasLimit);
    }

    protected AddressBook(String contractAddress, Web3j web3j, Credentials credentials,
            ContractGasProvider contractGasProvider) {
        super(BINARY, contractAddress, web3j, credentials, contractGasProvider);
    }

    @Deprecated
    protected AddressBook(String contractAddress, Web3j web3j,
            TransactionManager transactionManager, BigInteger gasPrice, BigInteger gasLimit) {
        super(BINARY, contractAddress, web3j, transactionManager, gasPrice, gasLimit);
    }

    protected AddressBook(String contractAddress, Web3j web3j,
            TransactionManager transactionManager, ContractGasProvider contractGasProvider) {
        super(BINARY, contractAddress, web3j, transactionManager, contractGasProvider);
    }

    public RemoteFunctionCall<TransactionReceipt> clearAddress(String _name) {
        final Function function = new Function(
                FUNC_CLEARADDRESS, 
                Arrays.<Type>asList(new org.web3j.abi.datatypes.Utf8String(_name)), 
                Collections.<TypeReference<?>>emptyList());
        return executeRemoteCallTransaction(function);
    }

    public static List<NameClearedEventResponse> getNameClearedEvents(
            TransactionReceipt transactionReceipt) {
        List<Contract.EventValuesWithLog> valueList = staticExtractEventParametersWithLog(NAMECLEARED_EVENT, transactionReceipt);
        ArrayList<NameClearedEventResponse> responses = new ArrayList<NameClearedEventResponse>(valueList.size());
        for (Contract.EventValuesWithLog eventValues : valueList) {
            NameClearedEventResponse typedResponse = new NameClearedEventResponse();
            typedResponse.log = eventValues.getLog();
            typedResponse.name = (byte[]) eventValues.getIndexedValues().get(0).getValue();
            typedResponse.clearAddress = (String) eventValues.getIndexedValues().get(1).getValue();
            responses.add(typedResponse);
        }
        return responses;
    }

    public static NameClearedEventResponse getNameClearedEventFromLog(Log log) {
        Contract.EventValuesWithLog eventValues = staticExtractEventParametersWithLog(NAMECLEARED_EVENT, log);
        NameClearedEventResponse typedResponse = new NameClearedEventResponse();
        typedResponse.log = log;
        typedResponse.name = (byte[]) eventValues.getIndexedValues().get(0).getValue();
        typedResponse.clearAddress = (String) eventValues.getIndexedValues().get(1).getValue();
        return typedResponse;
    }

    public Flowable<NameClearedEventResponse> nameClearedEventFlowable(EthFilter filter) {
        return web3j.ethLogFlowable(filter).map(log -> getNameClearedEventFromLog(log));
    }

    public Flowable<NameClearedEventResponse> nameClearedEventFlowable(
            DefaultBlockParameter startBlock, DefaultBlockParameter endBlock) {
        EthFilter filter = new EthFilter(startBlock, endBlock, getContractAddress());
        filter.addSingleTopic(EventEncoder.encode(NAMECLEARED_EVENT));
        return nameClearedEventFlowable(filter);
    }

    public static List<NameSetEventResponse> getNameSetEvents(
            TransactionReceipt transactionReceipt) {
        List<Contract.EventValuesWithLog> valueList = staticExtractEventParametersWithLog(NAMESET_EVENT, transactionReceipt);
        ArrayList<NameSetEventResponse> responses = new ArrayList<NameSetEventResponse>(valueList.size());
        for (Contract.EventValuesWithLog eventValues : valueList) {
            NameSetEventResponse typedResponse = new NameSetEventResponse();
            typedResponse.log = eventValues.getLog();
            typedResponse.name = (byte[]) eventValues.getIndexedValues().get(0).getValue();
            typedResponse.newAddress = (String) eventValues.getIndexedValues().get(1).getValue();
            responses.add(typedResponse);
        }
        return responses;
    }

    public static NameSetEventResponse getNameSetEventFromLog(Log log) {
        Contract.EventValuesWithLog eventValues = staticExtractEventParametersWithLog(NAMESET_EVENT, log);
        NameSetEventResponse typedResponse = new NameSetEventResponse();
        typedResponse.log = log;
        typedResponse.name = (byte[]) eventValues.getIndexedValues().get(0).getValue();
        typedResponse.newAddress = (String) eventValues.getIndexedValues().get(1).getValue();
        return typedResponse;
    }

    public Flowable<NameSetEventResponse> nameSetEventFlowable(EthFilter filter) {
        return web3j.ethLogFlowable(filter).map(log -> getNameSetEventFromLog(log));
    }

    public Flowable<NameSetEventResponse> nameSetEventFlowable(DefaultBlockParameter startBlock,
            DefaultBlockParameter endBlock) {
        EthFilter filter = new EthFilter(startBlock, endBlock, getContractAddress());
        filter.addSingleTopic(EventEncoder.encode(NAMESET_EVENT));
        return nameSetEventFlowable(filter);
    }

    public RemoteFunctionCall<TransactionReceipt> setAddress(String _name) {
        final Function function = new Function(
                FUNC_SETADDRESS, 
                Arrays.<Type>asList(new org.web3j.abi.datatypes.Utf8String(_name)), 
                Collections.<TypeReference<?>>emptyList());
        return executeRemoteCallTransaction(function);
    }

    public RemoteFunctionCall<String> resolve(String _name) {
        final Function function = new Function(FUNC_RESOLVE, 
                Arrays.<Type>asList(new org.web3j.abi.datatypes.Utf8String(_name)), 
                Arrays.<TypeReference<?>>asList(new TypeReference<Address>() {}));
        return executeRemoteCallSingleValueReturn(function, String.class);
    }

    @Deprecated
    public static AddressBook load(String contractAddress, Web3j web3j, Credentials credentials,
            BigInteger gasPrice, BigInteger gasLimit) {
        return new AddressBook(contractAddress, web3j, credentials, gasPrice, gasLimit);
    }

    @Deprecated
    public static AddressBook load(String contractAddress, Web3j web3j,
            TransactionManager transactionManager, BigInteger gasPrice, BigInteger gasLimit) {
        return new AddressBook(contractAddress, web3j, transactionManager, gasPrice, gasLimit);
    }

    public static AddressBook load(String contractAddress, Web3j web3j, Credentials credentials,
            ContractGasProvider contractGasProvider) {
        return new AddressBook(contractAddress, web3j, credentials, contractGasProvider);
    }

    public static AddressBook load(String contractAddress, Web3j web3j,
            TransactionManager transactionManager, ContractGasProvider contractGasProvider) {
        return new AddressBook(contractAddress, web3j, transactionManager, contractGasProvider);
    }

    public static RemoteCall<AddressBook> deploy(Web3j web3j, Credentials credentials,
            ContractGasProvider contractGasProvider) {
        return deployRemoteCall(AddressBook.class, web3j, credentials, contractGasProvider, getDeploymentBinary(), "");
    }

    @Deprecated
    public static RemoteCall<AddressBook> deploy(Web3j web3j, Credentials credentials,
            BigInteger gasPrice, BigInteger gasLimit) {
        return deployRemoteCall(AddressBook.class, web3j, credentials, gasPrice, gasLimit, getDeploymentBinary(), "");
    }

    public static RemoteCall<AddressBook> deploy(Web3j web3j, TransactionManager transactionManager,
            ContractGasProvider contractGasProvider) {
        return deployRemoteCall(AddressBook.class, web3j, transactionManager, contractGasProvider, getDeploymentBinary(), "");
    }

    @Deprecated
    public static RemoteCall<AddressBook> deploy(Web3j web3j, TransactionManager transactionManager,
            BigInteger gasPrice, BigInteger gasLimit) {
        return deployRemoteCall(AddressBook.class, web3j, transactionManager, gasPrice, gasLimit, getDeploymentBinary(), "");
    }

    public static void linkLibraries(List<Contract.LinkReference> references) {
        librariesLinkedBinary = linkBinaryWithReferences(BINARY, references);
    }

    private static String getDeploymentBinary() {
        if (librariesLinkedBinary != null) {
            return librariesLinkedBinary;
        } else {
            return BINARY;
        }
    }

    public static class NameClearedEventResponse extends BaseEventResponse {
        public byte[] name;

        public String clearAddress;
    }

    public static class NameSetEventResponse extends BaseEventResponse {
        public byte[] name;

        public String newAddress;
    }
}
