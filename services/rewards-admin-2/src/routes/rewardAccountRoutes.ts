import { Router } from 'express';
import { RewardAccountService } from '../services/rewardAccountService';

export function rewardAccountRoutes(service = new RewardAccountService()) {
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
