const express = require('express');
const cors = require('cors');

const app = express();
const port = process.env.PORT || 8081;

app.use(cors());
app.use(express.json());

app.get('/health', (_req, res) => {
  res.json({ status: 'UP', service: 'payment-microservice' });
});

app.post('/payments/simulate', (req, res) => {
  const { registrationId, nombre, apellido, numeroDocumento } = req.body;

  res.json({
    status: 'SUCCESS',
    message: 'Pago simulado exitosamente',
    transactionId: `SIM-${Date.now()}`,
    registrationId,
    payer: {
      nombre,
      apellido,
      numeroDocumento
    }
  });
});

app.listen(port, () => {
  console.log(`Payment microservice listening on port ${port}`);
});
