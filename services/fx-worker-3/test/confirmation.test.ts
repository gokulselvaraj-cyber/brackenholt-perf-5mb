import { ConfirmationService } from '../src/services/confirmationService';

describe('ConfirmationService', () => {
  it('returns undefined for unknown id 1', () => {
    expect(new ConfirmationService().get('nope-1')).toBeUndefined();
  });

  it('returns undefined for unknown id 2', () => {
    expect(new ConfirmationService().get('nope-2')).toBeUndefined();
  });

  it('returns undefined for unknown id 3', () => {
    expect(new ConfirmationService().get('nope-3')).toBeUndefined();
  });

  it('returns undefined for unknown id 4', () => {
    expect(new ConfirmationService().get('nope-4')).toBeUndefined();
  });

  it('returns undefined for unknown id 5', () => {
    expect(new ConfirmationService().get('nope-5')).toBeUndefined();
  });

  it('returns undefined for unknown id 6', () => {
    expect(new ConfirmationService().get('nope-6')).toBeUndefined();
  });

  it('returns undefined for unknown id 7', () => {
    expect(new ConfirmationService().get('nope-7')).toBeUndefined();
  });

  it('returns undefined for unknown id 8', () => {
    expect(new ConfirmationService().get('nope-8')).toBeUndefined();
  });

  it('returns undefined for unknown id 9', () => {
    expect(new ConfirmationService().get('nope-9')).toBeUndefined();
  });

  it('returns undefined for unknown id 10', () => {
    expect(new ConfirmationService().get('nope-10')).toBeUndefined();
  });

  it('returns undefined for unknown id 11', () => {
    expect(new ConfirmationService().get('nope-11')).toBeUndefined();
  });

  it('returns undefined for unknown id 12', () => {
    expect(new ConfirmationService().get('nope-12')).toBeUndefined();
  });

  it('returns undefined for unknown id 13', () => {
    expect(new ConfirmationService().get('nope-13')).toBeUndefined();
  });

  it('returns undefined for unknown id 14', () => {
    expect(new ConfirmationService().get('nope-14')).toBeUndefined();
  });

});
