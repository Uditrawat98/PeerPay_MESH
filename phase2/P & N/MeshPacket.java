package com.demo.upimesh.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import java.util.ArrayList;
import java.util.List;

/**
 * The over-the-wire format. This is what hops from phone to phone via Bluetooth.
 *
 * The intermediate phones can read the OUTER routing metadata (packetId, ttl,
 * hopCount, visitedDeviceIds, journeyHops, createdAt) because they need them for
 * forwarding and deduplication. They CANNOT read the encrypted payment payload
 * (`encryptedAesKey`, `iv`, `ciphertext`) — that is encrypted on the frontend
 * with the server's RSA public key + a per-transaction AES-256-GCM key.
 *
 * Intermediate devices must keep `encryptedAesKey`, `iv`, and `ciphertext`
 * completely unchanged during forwarding. Any single-bit modification causes
 * AES-GCM authentication tag verification to fail on the backend.
 *
 * NOTE on outer-field tampering:
 *   A malicious intermediate could change `packetId` or `createdAt`. That's why
 *   we use the SHA-256 hash of (encryptedAesKey, iv, ciphertext) as the
 *   idempotency key on the server.
 */
public class MeshPacket {

    @NotBlank
    private String packetId; // UUID, used by intermediates for gossip dedup

    @NotBlank
    private String encryptedAesKey; // base64(RSA-OAEP-SHA256 wrapped 256-bit AES key)

    @NotBlank
    private String iv; // base64(12-byte AES-GCM IV)

    @NotBlank
    private String ciphertext; // base64(AES-256-GCM ciphertext + 16-byte authentication tag)

    @NotNull
    private Long createdAt; // epoch millis, when sender created the packet

    @Min(0)
    private int ttl; // Hops remaining; intermediates decrement it

    @Min(0)
    private int hopCount; // Number of device-to-device relays so far

    private List<String> visitedDeviceIds = new ArrayList<>();

    private List<PacketHopRecord> journeyHops = new ArrayList<>();

    private Integer keyVersion; // Optional RSA public key version used to wrap the AES key

    public MeshPacket() {}

    public String getPacketId() { return packetId; }
    public void setPacketId(String packetId) { this.packetId = packetId; }

    public String getEncryptedAesKey() { return encryptedAesKey; }
    public void setEncryptedAesKey(String encryptedAesKey) { this.encryptedAesKey = encryptedAesKey; }

    public String getIv() { return iv; }
    public void setIv(String iv) { this.iv = iv; }

    public String getCiphertext() { return ciphertext; }
    public void setCiphertext(String ciphertext) { this.ciphertext = ciphertext; }

    public Long getCreatedAt() { return createdAt; }
    public void setCreatedAt(Long createdAt) { this.createdAt = createdAt; }

    public int getTtl() { return ttl; }
    public void setTtl(int ttl) { this.ttl = ttl; }

    public int getHopCount() { return hopCount; }
    public void setHopCount(int hopCount) { this.hopCount = hopCount; }

    public List<String> getVisitedDeviceIds() { return visitedDeviceIds; }
    public void setVisitedDeviceIds(List<String> visitedDeviceIds) {
        this.visitedDeviceIds = visitedDeviceIds == null
                ? new ArrayList<>()
                : new ArrayList<>(visitedDeviceIds);
    }

    public List<PacketHopRecord> getJourneyHops() { return journeyHops; }
    public void setJourneyHops(List<PacketHopRecord> journeyHops) {
        this.journeyHops = journeyHops == null
                ? new ArrayList<>()
                : new ArrayList<>(journeyHops);
    }

    public Integer getKeyVersion() { return keyVersion; }
    public void setKeyVersion(Integer keyVersion) { this.keyVersion = keyVersion; }
}

