import { Router } from 'express';
import { PromiseToPayService } from '../services/promiseToPayService';

export function promiseToPayRoutes(service = new PromiseToPayService()) {
  const r = Router();
  r.post('/', (req, res) => {
    try {
      res.status(201).json(service.save(req.body));
    } catch (e) {
      res.status(422).json({ code: 'VALIDATION_FAILED', message: String(e) });
    }
  });
  r.get('/:id', (req, res) => {
    const item = service.get(req.params.id);
    item ? res.json(item) : res.status(404).end();
  });
  return r;
}
