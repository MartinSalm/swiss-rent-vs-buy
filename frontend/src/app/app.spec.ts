import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { App } from './app';

describe('App', () => {
  let httpMock: HttpTestingController;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [App],
      providers: [provideHttpClient(), provideHttpClientTesting()],
    }).compileComponents();
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => httpMock.verify());

  it('should render the title', async () => {
    const fixture = TestBed.createComponent(App);
    fixture.detectChanges();
    httpMock.match('/api/parameters?canton=VD');
    httpMock.expectOne('/actuator/health').flush({ status: 'UP' });
    await fixture.whenStable();
    const page = fixture.nativeElement as HTMLElement;
    expect(page.querySelector('h1')?.textContent).toContain('Louer ou acheter ?');
  });

  it('should show backend up when health is UP', async () => {
    const fixture = TestBed.createComponent(App);
    fixture.detectChanges();
    httpMock.match('/api/parameters?canton=VD');
    httpMock.expectOne('/actuator/health').flush({ status: 'UP' });
    await fixture.whenStable();
    const page = fixture.nativeElement as HTMLElement;
    expect(page.querySelector('.status')?.textContent).toContain('Serveur : disponible');
  });

  it('should show backend down when health call fails', async () => {
    const fixture = TestBed.createComponent(App);
    fixture.detectChanges();
    httpMock.match('/api/parameters?canton=VD');
    httpMock.expectOne('/actuator/health').flush('', { status: 503, statusText: 'Unavailable' });
    await fixture.whenStable();
    const page = fixture.nativeElement as HTMLElement;
    expect(page.querySelector('.status')?.textContent).toContain('Serveur : indisponible');
  });
});
