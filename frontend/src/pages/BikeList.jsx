import React, { useState, useEffect } from 'react';
import axiosClient from '../api/axiosClient';
import { Link } from 'react-router-dom';

export default function BikeList() {
  const [bikes, setBikes] = useState([]);
  const [search, setSearch] = useState('');
  const [brand, setBrand] = useState('');

  useEffect(() => {
    fetchBikes();
  }, [search, brand]);

  const fetchBikes = async () => {
    const res = await axiosClient.get('/bikes', { params: { search, brand } });
    setBikes(res.data);
  };

  return (
    <div style={{ padding: 20 }}>
      <h2>Bikes</h2>
      <input placeholder="Search model" value={search} onChange={(e) => setSearch(e.target.value)} />
      <input placeholder="Filter brand" value={brand} onChange={(e) => setBrand(e.target.value)} />
      <ul>
        {bikes.map((bike) => (
          <li key={bike.bikeId}>
            <Link to={`/bikes/${bike.bikeId}`}>
              {bike.brand} {bike.modelName} - ₹{bike.price}
            </Link>
          </li>
        ))}
      </ul>
    </div>
  );
}
