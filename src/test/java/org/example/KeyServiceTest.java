package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class KeyServiceTest {

    @Test
    public void addKeyAndSecret() {
        KeyService keyService = new KeyService();
        keyService.addKeyAndSecret("mY-cUsTom-kEy", "My secret no one should know!");
        assertEquals("My secret no one should know!", keyService.getSecretFromKey("mY-cUsTom-kEy"));
    }

    @Test
    public void keyCanNotBeNull() {
        KeyService keyService = new KeyService();
        assertThrows(NullPointerException.class, () -> keyService.getSecretFromKey(null));
    }

    @Test
    public void keyAndSecretCanNotBeNull() {
        KeyService keyService = new KeyService();
        assertThrows(IllegalArgumentException.class, () -> keyService.getSecretFromKey(""));
    }

    @Test
    public void keyAndSecretDifrancesCanNotBeEqual() {
        KeyService keyService = new KeyService();
        keyService.addKeyAndSecret("X", "AAAAA");
        assertThrows(IllegalArgumentException.class, () -> keyService.getSecretFromKey("C"));
    }

}