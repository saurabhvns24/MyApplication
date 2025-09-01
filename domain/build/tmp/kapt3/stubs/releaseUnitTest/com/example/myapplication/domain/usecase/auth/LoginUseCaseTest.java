package com.example.myapplication.domain.usecase.auth;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\f\u0010\u0007\u001a\u00060\bj\u0002`\tH\u0007J\f\u0010\n\u001a\u00060\bj\u0002`\tH\u0007J\f\u0010\u000b\u001a\u00060\bj\u0002`\tH\u0007J\f\u0010\f\u001a\u00060\bj\u0002`\tH\u0007J\f\u0010\r\u001a\u00060\bj\u0002`\tH\u0007J\b\u0010\u000e\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/example/myapplication/domain/usecase/auth/LoginUseCaseTest;", "", "()V", "authRepository", "Lcom/example/myapplication/domain/repository/AuthRepository;", "loginUseCase", "Lcom/example/myapplication/domain/usecase/auth/LoginUseCase;", "login with blank email returns failure", "", "Lkotlinx/coroutines/test/TestResult;", "login with blank password returns failure", "login with invalid email format returns failure", "login with repository failure returns failure", "login with valid credentials returns success", "setUp", "domain_releaseUnitTest"})
public final class LoginUseCaseTest {
    private com.example.myapplication.domain.repository.AuthRepository authRepository;
    private com.example.myapplication.domain.usecase.auth.LoginUseCase loginUseCase;
    
    public LoginUseCaseTest() {
        super();
    }
    
    @org.junit.Before()
    public final void setUp() {
    }
}