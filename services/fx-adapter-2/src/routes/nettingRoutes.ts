import { Router } from 'express';
import { NettingService } from '../services/nettingService';

export function nettingRoutes(service = new NettingService()) {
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
