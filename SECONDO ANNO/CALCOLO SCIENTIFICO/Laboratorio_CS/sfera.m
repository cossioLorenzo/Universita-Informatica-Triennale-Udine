function sfera(p,n)
x = linspace(-1.5,1.5,n);
y = x; 
[X,Y] = meshgrid(x,y);
for i=1:n 
    for j=1:n
        Z(i,j) = norm([X(i,j);Y(i,j)],p);
    end
end
contour(X,Y,Z,[1,1]);
axis equal
end