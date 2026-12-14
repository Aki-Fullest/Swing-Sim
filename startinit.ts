let lastTime = performance.now();

function loop(now) {
  const dt = Math.min((now - lastTime) / 1000, 0.016); // cap at ~60fps
  lastTime = now;
  update(dt);
  render();
  requestAnimationFrame(loop);
}

class Body {
  constructor(x, y, mass = 1) {
    this.pos = { x, y };
    this.vel = { x: 0, y: 0 };
    this.acc = { x: 0, y: 0 };
    this.mass = mass;
  }

  applyForce(fx, fy) {
    // F = ma  →  a = F/m
    this.acc.x += fx / this.mass;
    this.acc.y += fy / this.mass;
  }

  update(dt) {
    this.vel.x += this.acc.x * dt;
    this.vel.y += this.acc.y * dt;
    this.pos.x += this.vel.x * dt;
    this.pos.y += this.vel.y * dt;
    this.acc.x = 0;
    this.acc.y = 0; // reset forces each frame
  }
}

function resolveElastic(a, b) {
  const dx = b.pos.x - a.pos.x;
  const dy = b.pos.y - a.pos.y;
  const dist = Math.hypot(dx, dy);
  const nx = dx / dist, ny = dy / dist; // normal

  // Relative velocity along normal
  const rvx = b.vel.x - a.vel.x;
  const rvy = b.vel.y - a.vel.y;
  const velAlongNormal = rvx * nx + rvy * ny;

  if (velAlongNormal > 0) return; // separating

  const restitution = 1; // 1 = perfectly elastic
  const impulse = -(1 + restitution) * velAlongNormal /
                  (1 / a.mass + 1 / b.mass);

  a.vel.x -= impulse * nx / a.mass;
  a.vel.y -= impulse * ny / a.mass;
  b.vel.x += impulse * nx / b.mass;
  b.vel.y += impulse * ny / b.mass;
}
