# WINERYSYS - Web Services SOAP para Gerenciamento de Vinhos

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![SOAP](https://img.shields.io/badge/SOAP-WebService-FF6B6B?style=for-the-badge&logo=soap&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)
![Jakarta EE](https://img.shields.io/badge/Jakarta_EE-WebServices-007396?style=for-the-badge&logo=eclipse-vert.x&logoColor=white)

## 👥 INTEGRANTES DO GRUPO

| Nome | RM |
|------|-----|
| **Isadora Meneghetti** | RM556326 |
| **Henrique Azevedo** | RM556707 |
| **Gustavo Ikeda** | RM554718 |
| **Ricardo Fernandes** | RM554597 |
| **Khadija Lima** | RM558971 |

---

## 📋 SOBRE O PROJETO

O **WinerySys** é um sistema de web services SOAP desenvolvido em Java para gerenciamento de estoque de vinhos. O projeto foi desenvolvido como parte da disciplina **Arquitetura SOA e Web Services** e demonstra a implementação completa de uma arquitetura orientada a serviços, com componentes de publicação (server) e consumo (client) de serviços SOAP.

### 🎯 Funcionalidades Implementadas

#### Serviços Publicados (Server - WinerySys)
- ✅ **WineStockService**: Serviço para consulta de menu e realização de pedidos
  - `getMenu()`: Retorna lista de vinhos disponíveis com preços
  - `placeOrder(name, quantity)`: Realiza pedido de um vinho específico

- ✅ **WineWarningService**: Serviço para emissão de alertas de estoque
  - `sendWarn()`: Retorna mensagem de alerta quando estoque está insuficiente

#### Clientes Consumidores (Consumer)
- ✅ **WineStockClient** (ApplicationClient1): Consome o serviço de menu de vinhos
- ✅ **WineOrderClient** (ApplicationClient2): Consome ambos os serviços (pedidos e alertas)

---

## 🏗️ ESTRUTURA DO PROJETO

```
Winery/
├── Publisher/
│   └── WinerySys/
│       ├── src/main/java/br/com/fiap/winery/
│       │   ├── WineStockService.java (interface)
│       │   ├── WineStockServiceImplementation.java
│       │   ├── WineWarningService.java (interface)
│       │   ├── WineWarningServiceImplementation.java
│       │   └── Loader.java (publicador dos serviços)
│       └── pom.xml
│
└── Consumer/
    ├── WineStockClient/
    │   ├── src/main/java/br/com/fiap/winery/
    │   │   └── ApplicationClient1.java
    │   │   └── (classes geradas pelo wsimport)
    │   └── pom.xml
    │
    └── WineOrderClient/
        ├── src/main/java/br/com/fiap/winery/
        │   ├── ApplicationClient2.java
        │   └── (classes geradas pelo wsimport)
        └── pom.xml
```

---

## 🌐 LINK DO REPOSITÓRIO

**Repositório principal:** [https://github.com/isadorameneghetti/checkpoint01-web](https://github.com/isadorameneghetti/checkpoint01-web)

**Branch do projeto:** `main`

---

## 🧠 CONCEITOS DE SOAP E WEB SERVICES UTILIZADOS

Este projeto foi desenvolvido aplicando todos os conceitos abordados em aula sobre arquitetura SOA e Web Services SOAP:

| Conceito | Descrição | Implementação |
|----------|-----------|---------------|
| **@WebService** | Anotação para definir um endpoint de serviço | Interfaces e classes de implementação |
| **@SOAPBinding** | Define o estilo de binding (RPC/Document) | `style = Style.RPC` em todas as interfaces |
| **@WebMethod** | Define métodos expostos como operações de serviço | `getMenu()`, `placeOrder()`, `sendWarn()` |
| **Publicação de Endpoint** | Publicação de serviços usando `Endpoint.publish()` | Classe `Loader` com portas 8085 e 8086 |
| **Geração de Stubs (wsimport)** | Geração automática de classes cliente a partir do WSDL | Plugin `jaxws-maven-plugin` |
| **QName** | Identificação qualificada de serviços XML | Namespace e localPart para acesso aos serviços |
| **Service.create()** | Criação dinâmica de proxies de serviço | Nos clientes `ApplicationClient1` e `ApplicationClient2` |
| **WSDL** | Web Services Description Language | Gerado automaticamente nos endpoints |
| **Namespace** | Identificação única do serviço | `http://winery.fiap.com.br/` |

---

## 🚀 COMO EXECUTAR O PROJETO

### Pré-requisitos

- [Java JDK 17+](https://www.oracle.com/java/technologies/javase-downloads.html)
- [Apache Maven](https://maven.apache.org/download.cgi)
- IDE (IntelliJ IDEA, Eclipse, VS Code)
- Navegador web para verificar WSDL

## 📊 EXEMPLOS DE EXECUÇÃO

### Servidor publicando os serviços
```text
Serviço WineStockService publicado!
WSDL disponível em: http://localhost:8085/WineStockService?wsdl
Serviço WineWarningService publicado!
WSDL disponível em: http://localhost:8086/WineWarningService?wsdl

Serviços rodando! Pressione Ctrl+C para parar.
```

### Cliente 1 - Consultando menu
```text
Conectando ao serviço WineStock...
Conectado com sucesso!

RESPOSTA DO SERVIDOR:
=== MENU DE VINHOS ===
Tipo de Uva       | Preço
-------------------|------
Cabernet Sauvignon | R$ 89,90
Merlot             | R$ 65,50
Malbec             | R$ 79,90
Chardonnay         | R$ 59,90
Sauvignon Blanc    | R$ 69,90
Pinot Noir         | R$ 120,00
======================
```

### Cliente 2 - Realizando pedido e recebendo alerta
```text
Conectando aos serviços...
Pedido confirmado! 3 unidade(s) de Malbec - Total: R$ 239,70
ALERTA: Estoque insuficiente!
Alguns vinhos estão com quantidade abaixo do mínimo necessário.
Por favor, realize novos pedidos de reposição.
```

---

## 🛠️ TECNOLOGIAS UTILIZADAS

| Tecnologia | Versão | Finalidade |
|------------|--------|------------|
| Java | 17+ | Linguagem de programação |
| Maven | 3.8+ | Gerenciamento de dependências e build |
| JAX-WS | 4.0.1 | API para web services SOAP |
| Jakarta EE | 9+ | Especificações para web services |
| jaxws-rt | 4.0.1 | Implementação de referência JAX-WS |
| jaxws-maven-plugin | 4.0.1 | Geração de stubs a partir do WSDL |

---

## 📝 CONFIGURAÇÕES IMPORTANTES

### Dependência principal (pom.xml)
```xml
<dependency>
    <groupId>com.sun.xml.ws</groupId>
    <artifactId>jaxws-rt</artifactId>
    <version>4.0.1</version>
</dependency>
```

### Plugin para geração de clientes
```xml
<plugin>
    <groupId>com.sun.xml.ws</groupId>
    <artifactId>jaxws-maven-plugin</artifactId>
    <version>4.0.1</version>
    <configuration>
        <wsdlUrls>
            <wsdlUrl>http://localhost:8085/WineStockService?wsdl</wsdlUrl>
            <wsdlUrl>http://localhost:8086/WineWarningService?wsdl</wsdlUrl>
        </wsdlUrls>
    </configuration>
</plugin>
```

---

## 🧪 VALIDAÇÃO DOS SERVIÇOS

### Verificação manual com navegador
Acesse as URLs dos WSDLs para verificar se os serviços estão publicados:
- [http://localhost:8085/WineStockService?wsdl](http://localhost:8085/WineStockService?wsdl)
- [http://localhost:8086/WineWarningService?wsdl](http://localhost:8086/WineWarningService?wsdl)

### Verificação com ferramentas SOAP
Ferramentas como **SoapUI** ou **Postman** podem ser utilizadas para testar as operações:

**Operação getMenu:**
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/">
   <soapenv:Body>
      <getMenu/>
   </soapenv:Body>
</soapenv:Envelope>
```

**Operação placeOrder:**
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/">
   <soapenv:Body>
      <placeOrder>
         <arg0>Malbec</arg0>
         <arg1>3</arg1>
      </placeOrder>
   </soapenv:Body>
</soapenv:Envelope>
```

## 📚 DISCIPLINA

**Arquitetura SOA e Web Services**

Professor: **Carlos Eduardo Machado de Oliveira**

FACULDADE FIAP - 2026

---

## 📄 LICENÇA

Este projeto foi desenvolvido para fins educacionais. Todos os direitos reservados aos autores.

---