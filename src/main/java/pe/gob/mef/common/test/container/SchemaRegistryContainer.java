package pe.gob.mef.common.test.container;

import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.KafkaContainer;
import org.testcontainers.containers.Network;
import org.testcontainers.utility.DockerImageName;

public class SchemaRegistryContainer extends GenericContainer<SchemaRegistryContainer> {
  public SchemaRegistryContainer(String version) {
    super(DockerImageName.parse((String) ("confluentinc/cp-schema-registry:" + version)));
    this.withExposedPorts(new Integer[] {8081});
  }

  public SchemaRegistryContainer withKafka(KafkaContainer kafka) {
    return this.withKafka(kafka.getNetwork(), (String) kafka.getNetworkAliases().get(0) + ":9092");
  }

  public SchemaRegistryContainer withKafka(Network network, String bootstrapServers) {
    this.withNetwork(network);
    this.withEnv("SCHEMA_REGISTRY_HOST_NAME", "schema-registry");
    this.withEnv("SCHEMA_REGISTRY_LISTENERS", "http://0.0.0.0:8081");
    this.withEnv("SCHEMA_REGISTRY_KAFKASTORE_BOOTSTRAP_SERVERS", "PLAINTEXT://" + bootstrapServers);
    return (SchemaRegistryContainer) this.self();
  }

  @SuppressWarnings("deprecation")
  public String getSchemaRegistryUrl() {
    return "http://" + this.getContainerIpAddress() + ":" + this.getMappedPort(8081);
  }
}

