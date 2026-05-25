package kr.hs.yakpari.service;

public interface TokenService {
    String createNewAccessToken(String refreshToken) throws Exception;
}
